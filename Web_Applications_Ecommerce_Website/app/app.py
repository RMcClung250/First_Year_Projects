from datetime import datetime
from flask import Flask, render_template, request, session, redirect, url_for
from flask_wtf import FlaskForm
from wtforms import StringField, SubmitField, HiddenField
from wtforms.validators import DataRequired, Length, Regexp
from flask_bootstrap import Bootstrap
from flask_sqlalchemy import SQLAlchemy
from flask import flash
from wtforms.fields import EmailField
from wtforms.validators import Email
from flask import jsonify

app = Flask(__name__)
bootstrap = Bootstrap(app)
app.config['SECRET_KEY'] = "top secret password don't tell anyone this"
app.config['SQLALCHEMY_DATABASE_URI'] = 'sqlite:///flowers.sqlite3'
db = SQLAlchemy(app)

# Model for flower product
class Flower(db.Model):
    __tablename__ = 'flowers'
    id = db.Column(db.Integer, primary_key=True)
    name = db.Column(db.String(64), index=True, unique=True)
    season = db.Column(db.String(64))
    description = db.Column(db.Text)
    price = db.Column(db.Float)
    environmental_impact = db.Column(db.String(64))
    image_url = db.Column(db.String(128))  # for image path

# --------- Forms ------------ #
class ReviewForm(FlaskForm):
    flower_id = HiddenField()
    review = StringField('Review', validators=[DataRequired(), Length(min=0, max=200)])
    submit = SubmitField('Submit')

class CheckoutForm(FlaskForm):
    name = StringField('Full Name', validators=[DataRequired(message="Please enter your full name")])
    address = StringField('Address', validators=[DataRequired(message="Please enter your complete address")])
    postcode = StringField('Postcode', validators=[
        DataRequired(message="Please enter your postcode"),
        Regexp(r'^[A-Z]{1,2}\d{1,2}[A-Z]?\s?\d[A-Z]{2}$', flags=0, message="Please enter a valid UK postcode")
    ])
    email_address = EmailField('Email Address', validators=[
        DataRequired(message="Please enter your email address"),
        Email(message="Please enter a valid email address")
    ])
    card_number = StringField('Credit Card Number', validators=[
        DataRequired(), Regexp(r'^[\d\s-]{16,19}$', message="Please enter a valid card number")
    ])
    submit = SubmitField('Confirm Payment')

class Review(db.Model):
    id = db.Column(db.Integer, primary_key=True)
    flower_id = db.Column(db.Integer, db.ForeignKey('flowers.id'), nullable=False)
    review = db.Column(db.Text, nullable=False)
    date_created = db.Column(db.DateTime, default=datetime.utcnow)

# --------- Routes ------------ #
@app.route('/')
def galleryPage():
    sort_by = request.args.get('sort', 'name')
    valid_sort_fields = {'name': Flower.name, 'price': Flower.price, 'impact': Flower.environmental_impact}
    sort_column = valid_sort_fields.get(sort_by, Flower.name)
    flowers = Flower.query.order_by(sort_column).all()
    return render_template('index.html', flowers=flowers)

@app.route("/getDescription/<int:flowerID>")
def get_description(flowerID):
    flower = Flower.query.get_or_404(flowerID)
    return jsonify({"description": flower.description})

@app.route('/flower/<int:flowerId>', methods=['GET', 'POST'])
def singleProductPage(flowerId):
    flower = Flower.query.get_or_404(flowerId)  # Raises an error if record isn't found
    form = ReviewForm()

    if form.validate_on_submit():
        new_review = Review(flower_id=flower.id, review=form.review.data)
        db.session.add(new_review)
        db.session.commit()
        flash("Review submitted successfully!", "success")
        return render_template('reviewSuccess.html', flower=flower, review=form.review.data)

    reviews = Review.query.filter_by(flower_id=flower.id).all()
    
    # Debugging step: print the reviews to see if any exist
    print("Reviews:", reviews)  # Check if reviews are being fetched

    return render_template('singleFlower.html', flower=flower, form=form, reviews=reviews)

@app.route('/add_to_basket', methods=['POST'])
def addToBasket():
    flower_id = int(request.form.get('flowerId'))
    quantity = int(request.form.get('quantity', 1))  # Default to 1 if not provided

    if 'basket' not in session:
        session['basket'] = {}

    basket = session['basket']

    # Increment quantity if flower already in basket
    if str(flower_id) in basket:
        basket[str(flower_id)] += quantity
    else:
        basket[str(flower_id)] = quantity

    session['basket'] = basket
    session.modified = True

    flash("Item(s) added to basket successfully!", "success")
    return redirect(url_for('galleryPage'))

@app.route('/basket')
def basketPage():
    basket = session.get('basket', {})

    if isinstance(basket, list):
        basket = {str(flower_id): 1 for flower_id in basket}
        session['basket'] = basket
        session.modified = True

    items = []
    total_price = 0

    for flower_id_str, quantity in basket.items():
        flower = Flower.query.get(int(flower_id_str))
        if flower:
            item_total = flower.price * quantity
            total_price += item_total
            items.append({
                'flower': flower,
                'quantity': quantity,
                'total': item_total
            })

    return render_template('basket.html', items=items, total=total_price)

@app.route('/remove_from_basket/<int:flowerId>')
def removeFromBasket(flowerId):
    basket = session.get('basket', {})

    flower_id_str = str(flowerId)

    if flower_id_str in basket:
        if basket[flower_id_str] > 1:
            basket[flower_id_str] -= 1
        else:
            del basket[flower_id_str]

        session['basket'] = basket
        session.modified = True
        flash("Item removed from basket.", "info")
    else:
        flash("Item not found in basket.", "warning")

    return redirect(url_for('basketPage'))

@app.route('/checkout', methods=['GET', 'POST'])
def checkout():
    form = CheckoutForm()

    basket = session.get('basket', {})
    items = []
    total_cost = 0

    for flower_id_str, quantity in basket.items():
        flower = Flower.query.get(int(flower_id_str))
        if flower:
            item_total = flower.price * quantity
            total_cost += item_total
            items.append({
                'name': flower.name,
                'price': flower.price,
                'quantity': quantity
            })

    if form.validate_on_submit():
        session.pop('basket', None)  # Clear basket after checkout
        return render_template('checkoutSuccess.html', name=form.name.data)

    return render_template('checkout.html', form=form, basket=items, total_cost=total_cost)

if __name__ == '__main__':
    app.run(debug=True, host='0.0.0.0')

