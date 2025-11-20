from app import app, db, Flower

with app.app_context():
    # Drop and recreate the database
    db.drop_all()
    db.create_all()

    # Flower products sold
    flowers = [
        Flower(
            name = "Sunflower",
            season = "Summer",
            description = "Tall and bright, sunflowers bring joy to any garden.",
            price = 5.99,
            environmental_impact = "Low",
            image_url = "/static/sunflower.jpg"
        ),
        Flower(
            name = "Rose",
            season = "Spring",
            description = "A classic romantic flower with a lovely scent.",
            price = 7.50,
            environmental_impact = "Medium",
            image_url = "/static/rose.jpg"
        ),
        Flower(
            name = "Lily",
            season = "Summer",
            description = "Elegant white petals and a strong fragrance.",
            price = 6.25,
            environmental_impact = "Low",
            image_url = "/static/lily.jpg"
        ),
        Flower(
            name = "Tulip",
            season = "Spring",
            description = "A cheerful bloom in a variety of colors.",
            price = 4.95,
            environmental_impact = "Low",
            image_url = "/static/tulip.jpg"
        ),
        Flower(
            name = "Hyacinth",
            season = "Spring",
            description = "Beautifully fragrant, and perfect for adding a splash of cheer to your home or garden.",
            price = 7.00,
            environmental_impact = "Medium",
            image_url = "/static/hyacinth.jpg"
        ),
        Flower(
            name = "Lavendar",
            season = "Summer",
            description = "Known for its calming scent and soft purple flowers, it's great for relaxation",
            price = 4.00,
            environmental_impact = "Low",
            image_url = "/static/lavendar.jpg"
        ),
        Flower(
            name = "Orchid",
            season = "Year-round",
            description = "Elegant and exotic, orchids are a sophisticated choice.",
            price = 9.00,
            environmental_impact = "Medium",
            image_url = "/static/orchid.jpg"
        ),
        Flower(
            name = "Sweet pea",
            season = "Spring",
            description = "Delicate, fragrant flowers that add charm and scent to any bouquet. Their pastel shades are a springtime favorite.",
            price = 8.90,
            environmental_impact = "Low",
            image_url = "/static/sweetpea.jpg"
        ),
        Flower(
            name = "Peony",
            season = "Spring",
            description = "Lush, fragrant flowers. Their full blooms make a luxurious statement.",
            price = 6.20,
            environmental_impact = "Medium",
            image_url = "/static/peony.jpg"
        ),
        Flower(
            name = "Hibiscus",
            season = "Summer",
            description = "Large, tropical blooms with vivid colors. They bring a tropical flair to arrangements and attract pollinators.",
            price = 5.60,
            environmental_impact = "Medium",
            image_url = "/static/hibiscus.jpg"
        ),
        Flower(
            name = "Marigold",
            season = "Summer",
            description = "Hardy, vibrant flowers known for their resilience and pest-repelling properties",
            price = 4.20,
            environmental_impact = "Low",
            image_url = "/static/marigold.jpg"
        ),
        Flower(
            name = "Daffodil",
            season = "Spring",
            description = "Bright yellow blooms that signal the start of spring. Daffodils are cheerful and hardy, making them perfect for gardens or vases.",
            price = 4.85,
            environmental_impact = "Low",
            image_url = "/static/daffodil.jpg"
        )
    ]

    # Add to session and commit to db
    for flower in flowers:
        db.session.add(flower)

    db.session.commit()
    print("Database populated successfully.")

