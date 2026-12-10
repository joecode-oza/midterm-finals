# program 3
# bst user input
MAX_VALUES = 100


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


def count_nodes(root):
    if root is None:
        return 0
    return 1 + count_nodes(root.left) + count_nodes(root.right)


def count_leaves(root):
    if root is None:
        return 0
    if root.left is None and root.right is None:
        return 1
    return count_leaves(root.left) + count_leaves(root.right)


def height(root):
    if root is None:
        return 0
    return 1 + max(height(root.left), height(root.right))


def read_values():
    while True:
        raw = input(
            f"Enter up to {MAX_VALUES} space-separated integers (blank line for empty tree): "
        ).strip()
        if raw == "":
            return []

        tokens = raw.split()
        if len(tokens) > MAX_VALUES:
            print(f"Error: Please enter at most {MAX_VALUES} integers. Try again.")
            continue

        values = []
        valid = True
        for token in tokens:
            try:
                values.append(int(token))
            except ValueError:
                print(f"Error: '{token}' is not a valid integer. Please re-enter the full list.")
                valid = False
                break

        if valid:
            return values


def main():
    values = read_values()
    root = build_bst(values)

    print("Preorder Traversal :", preorder(root))
    print("Inorder Traversal  :", inorder(root))
    print("Postorder Traversal:", postorder(root))
    print("Unique Nodes       :", count_nodes(root))
    print("Leaf Nodes         :", count_leaves(root))
    print("Tree Height        :", height(root))


if __name__ == "__main__":
    main()