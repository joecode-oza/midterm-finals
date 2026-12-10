# program 5
# mirror subtree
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


def mirror_copy(root):
    if root is None:
        return None
    return Node(
        root.value,
        left=mirror_copy(root.right),
        right=mirror_copy(root.left),
    )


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


def explain_bst_violation():
    """Explain why a mirrored tree generally violates the standard BST property."""
    print(
        "\nWhy a mirrored tree is generally not a standard BST:\n"
        "A standard Binary Search Tree requires every node's left subtree to contain "
        "smaller values and its right subtree to contain larger values. Mirroring swaps "
        "left and right children at every node, placing larger values on the left and "
        "smaller values on the right. The only exceptions are empty trees or single-node "
        "trees (and degenerate single-value trees), where ordering comparisons do not conflict."
    )


def main():
    values = [40, 20, 60, 10, 30, 50, 70, 20]
    orig_root = build_bst(values)

    orig_pre = preorder(orig_root)
    orig_in = inorder(orig_root)
    orig_post = postorder(orig_root)

    print("Original Preorder :", orig_pre)
    print("Original Inorder  :", orig_in)
    print("Original Postorder:", orig_post)

    mirrored_root = mirror_copy(orig_root)

    mirror_pre = preorder(mirrored_root)
    mirror_in = inorder(mirrored_root)
    mirror_post = postorder(mirrored_root)

    print("\nMirrored Preorder :", mirror_pre)
    print("Mirrored Inorder  :", mirror_in)
    print("Mirrored Postorder:", mirror_post)

    # verification
    assert orig_in == [10, 20, 30, 40, 50, 60, 70]
    assert mirror_in == list(reversed(orig_in))
    assert preorder(orig_root) == orig_pre
    assert inorder(orig_root) == orig_in
    assert postorder(orig_root) == orig_post
    assert mirrored_root is not orig_root
    assert mirror_copy(None) is None

    single_node = Node(42)
    single_mirror = mirror_copy(single_node)
    assert inorder(single_mirror) == inorder(single_node) == [42]

    print("\nVerification passed: Mirrored inorder equals reversed original inorder, "
          "original tree is unchanged, and mirrored root is a distinct object.")
    explain_bst_violation()


if __name__ == "__main__":
    main()