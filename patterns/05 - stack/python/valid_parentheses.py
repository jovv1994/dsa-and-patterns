def solve(text: str) -> bool:
    """Checks whether parentheses, brackets, and braces in a string are balanced.

    Pattern: Stack (LIFO)
    Time Complexity: O(n)
    Space Complexity: O(n)

    Args:
        text: The input string containing brackets to validate.

    Returns:
        True if all brackets are properly closed and nested, False otherwise.
    """
    stack: list[str] = []

    if len(text) % 2 != 0:
        return False

    for c in text:
        if c == "(" or c == "[" or c == "{":
            stack.append(c)
        elif c == ")" or c == "]" or c == "}":
            if not stack:
                return False

            top = stack.pop()

            if (
                (top == "(" and c != ")")
                or (top == "[" and c != "]")
                or (top == "{" and c != "}")
            ):
                return False

    return len(stack) == 0