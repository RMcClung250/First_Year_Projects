import numpy as np
import math

# Reads transaction history from a file and constructs purchase matrix
def read_history(filename):
    with open(filename, 'r') as file:
        Number_of_Customers, Number_of_Items, Number_of_Transactions = map(int, file.readline().split())
        purchase_matrix = np.zeros((Number_of_Customers, Number_of_Items))
        transactions = 0
        
        for line in file:
            Customer_ID, Item_ID = map(int, line.split())
            if purchase_matrix[Customer_ID - 1][Item_ID - 1] == 0:
                transactions += 1
            purchase_matrix[Customer_ID - 1][Item_ID - 1] = 1
    
    print(f"Positive entries: {transactions}")
    return purchase_matrix


# Computes the cosine similarity angle between item purchase vectors
def compute_angles(purchase_matrix):
    Number_of_Items = purchase_matrix.shape[1]
    angles = np.full((Number_of_Items, Number_of_Items), 180.0)
    total_angles = 0
    count = 0
    
    for i in range(Number_of_Items):
        for j in range(i + 1, Number_of_Items):
            vec_i = purchase_matrix[:, i]
            vec_j = purchase_matrix[:, j]
            
            dot_product = np.dot(vec_i, vec_j)
            norm_i = np.linalg.norm(vec_i)
            norm_j = np.linalg.norm(vec_j)
            
            if norm_i > 0 and norm_j > 0:
                cos_theta = dot_product / (norm_i * norm_j)
                theta = math.degrees(math.acos(np.clip(cos_theta, -1.0, 1.0)))
                angles[i][j] = angles[j][i] = theta
                total_angles += theta
                count += 1
    
    average_angle = total_angles / count if count > 0 else 0
    print(f"Average angle: {average_angle:.2f}")
    return angles


# Processes queries by recommending the most similar items based on angle calculations
def process_queries(filename, angles, purchase_matrix):
    with open(filename, 'r') as file:
        for line in file:
            shopping_cart = list(map(int, line.split())) # Read list of items in shopping cart
            print(f"Shopping cart: {' '.join(map(str, shopping_cart))}") # Display shopping cart
            recommendations = {} # Dictionary to store recommended items
            
            for item in shopping_cart:
                item_idx = item - 1 # Convert item_id to zero-based index
                Match_ID = None
                Min_Angle = 180.0 # Start with worst possible angle
                
                for other_item in range(len(angles)):
                    if other_item + 1 not in shopping_cart and angles[item_idx][other_item] < Min_Angle: # Ensure not recommending item already in shopping cart
                        Match_ID = other_item + 1
                        Min_Angle = angles[item_idx][other_item]
                
                if Min_Angle < 90: # Suitable match
                    print(f"Item: {item} ; match: {Match_ID} ; angle: {Min_Angle:.2f}")
                    recommendations[Match_ID] = Min_Angle
                else: # Not a strong match
                    print(f"Item: {item} no match")
            
            sorted_recommendations = sorted(recommendations.items(), key=lambda x: x[1]) # Sort recommendations by angle
            recommended_items = [str(item) for item, _ in sorted_recommendations] # Extract item
            print(f"Recommend: {' '.join(recommended_items)}")

def main():
    purchase_matrix = read_history("history.txt")
    angles = compute_angles(purchase_matrix)
    process_queries("queries.txt", angles, purchase_matrix)

if __name__ == "__main__":
    main()
