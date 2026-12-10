# program 4
# analyze bst subtree
class Node:
    def __init__(self, value, left=None, right=None):
        self.value = value
        self.left = left
        self.right = right


def insert(root, value):
    if root is None:
        return Node(value)
    if value < root.value:
        root.left = insert(root.left, value)
    elif value > root.value:
        root.right = insert(root.right, value)
    return root


def build_bst(values):
    root = None
    for val in values:
        root = insert(root, val)
    return root


def search(root, key):
    current = root
    while current is not None:
        if key == current.value:
            return current
        elif key < current.value:
            current = current.left
        else:
            current = current.right
    return None


def preorder(root):
    if root is None:
        return []
    return [root.value] + preorder(root.left) + preorder(root.right)


def inorder(root):
    if root is None:
        return []
    return inorder(root.left) + [root.value] + inorder(root.right)


def postorder(root):
    if root is None:
        return []
    return postorder(root.left) + postorder(root.right) + [root.value]


def subtree_count(node):
    if node is None:
        return 0
    return 1 + subtree_count(node.left) + subtree_count(node.right)


def subtree_sum(node):
    if node is None:
        return 0
    return node.value + subtree_sum(node.left) + subtree_sum(node.right)


def read_search_key():
    while True:
        raw = input("Enter an integer search key: ").strip()
        try:
            return int(raw)
        except ValueError:
            print(f"Error: '{raw}' is not a valid integer. Please try again.")


def main():
    values = [50, 30, 70, 20, 40, 60, 80, 35, 45]
    root = build_bst(values)

    print("Full Tree Preorder :", preorder(root))
    print("Full Tree Inorder  :", inorder(root))
    print("Full Tree Postorder:", postorder(root))

    key = read_search_key()
    target_node = search(root, key)

    if target_node is None:
        print("Value not found")
    else:
        sub_in = inorder(target_node)
        sub_count = subtree_count(target_node)
        sub_sum = subtree_sum(target_node)

        print(f"\nSubtree rooted at {key}:")
        print("Subtree Preorder :", preorder(target_node))
        print("Subtree Inorder  :", sub_in)
        print("Subtree Postorder:", postorder(target_node))
        print("Subtree Node Cnt :", sub_count)
        print("Subtree Value Sum:", sub_sum)


if __name__ == "__main__":
    main()