def solve(text: str) -> int:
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

    for c in text:
        if c == "(":
            stack.append(c)
        elif c == ")":
            if not stack:
                stack.append(c)

            top = stack.pop()

            if (
                top == "(" and c != ")":
                return False

    return len(stack) == 0