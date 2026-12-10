# program 2
# binary search tree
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
    # If value == root.value, ignore duplicate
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


def main():
    insertion_list = [50, 30, 70, 20, 40, 60, 80, 30]
    root = build_bst(insertion_list)

    pre_result = preorder(root)
    in_result = inorder(root)
    post_result = postorder(root)

    print("Original Insertion List:", insertion_list)
    print("Preorder Traversal     :", pre_result)
    print("Inorder Traversal      :", in_result)
    print("Postorder Traversal    :", post_result)

    # verification
    assert in_result == [20, 30, 40, 50, 60, 70, 80]
    assert len(pre_result) == len(in_result) == len(post_result) == 7
    assert build_bst([]) is None


if __name__ == "__main__":
    main()