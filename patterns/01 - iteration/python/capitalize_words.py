def solve(text: str) -> str:
    """Capitalizes the first letter of every word in a string.

    Pattern: Iteration
    Time Complexity: O(n)
    Space Complexity: O(n)

    Args:
        texto: The string to analyze.

    Returns:
        A new string with each word capitalized.
    """
    result: list[str] = []

    for i in range(len(text)):

        if text[i] != " " and (i == 0 or text[i - 1] == " "):
            result.append(text[i].upper())
        else:
            result.append(text[i])

    return "".join(result)
