# program 1
# post, pre, inorder traversal
class Node:
    def __init__(self, value, left=None, right=None):
        self.value = value
        self.left = left
        self.right = right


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


def build_fixed_tree():
    node_2 = Node(2)
    node_7 = Node(7)
    node_5 = Node(5, left=node_2, right=node_7)

    node_12 = Node(12)
    node_20 = Node(20)
    node_15 = Node(15, left=node_12, right=node_20)

    return Node(10, left=node_5, right=node_15)


def main():
    root = build_fixed_tree()

    pre_result = preorder(root)
    in_result = inorder(root)
    post_result = postorder(root)

    print("Preorder Traversal :", pre_result)
    print("Inorder Traversal  :", in_result)
    print("Postorder Traversal:", post_result)

    # verificatiuon
    assert pre_result[0] == 10, "First preorder value must be 10"
    assert post_result[-1] == 10, "Final postorder value must be 10"
    assert len(pre_result) == len(in_result) == len(post_result) == 7
    assert set(pre_result) == {10, 5, 15, 2, 7, 12, 20}
    assert preorder(None) == [] and inorder(None) == [] and postorder(None) == []


if __name__ == "__main__":
    main()