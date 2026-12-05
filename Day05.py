from itertools import product


def get_file_data(file_name):
    f = open(file_name)
    data = []
    for line in f:
        data.append(line.rstrip())
    return data


def do_button(initial_value, button_to_press):

    if button_to_press.startswith('[/'):
        operand = int(button_to_press[len('[/'):-1])
        return initial_value // operand

    elif button_to_press.startswith('[*'):
        operand = int(button_to_press[len('[*'):-1])
        return initial_value * operand

    elif len(button_to_press) == 3:
        operand = int(button_to_press[1:-1])
        return initial_value * 10 + operand

    elif button_to_press == '[oct]':
        return int(oct(initial_value)[2:])

    elif '->' in button_to_press:
        find, replace = button_to_press[1:-1].split('->')
        return int(str(initial_value).replace(find, replace))

    elif button_to_press == '[bksp]':
        return initial_value // 10

    else:
        return -1


buttons = get_file_data("input_file")[0].split(" ")

values = set([])

for i in range(1, 4):
    result = list(product(buttons, repeat=i))

    for button_combination in result:
        value = 0
        for b in button_combination:
            value = do_button(value, b)
        if value < 10000:
            values.add(value)

print("Part one answer: " + str(sum(values)))

button_presses = [(0, 0)]
part_two_values = set([])

while len(button_presses) != 0:

    presses, value = button_presses[0]
    button_presses.pop(0)

    if value in part_two_values:
        continue
    else:
        part_two_values.add(value)

    for button in buttons:
        updated_value = do_button(value, button)
        if updated_value < 10000:
            button_presses.append((presses + 1, updated_value))

print("Part two answer:", sum(part_two_values))
