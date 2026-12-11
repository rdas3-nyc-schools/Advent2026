def get_file_data(file_name):
    f = open(file_name)
    data = []
    for line in f:
        data.append(line.rstrip())
    return data


def do_instruction(instruction, acc):
    components = instruction.split(" ")
    if "if" in components:
        operation = components[7]
        second = int(components[8])
        if operation == '<':
            if not acc < second:
                return acc
        if operation == '>':
            if not acc > second:
                return acc


    first = components[2]
    operation = components[3]
    second = components[4]
    if first == "acc":
        second = int(second)
        if operation == '+':
            return acc + second
        if operation == '-':
            return acc - second
    if second == "acc":
        first = int(first)
        if operation == '+':
            return first + acc
        if operation == '-':
            return first - acc

    return acc



file_data = get_file_data("input_file")

acc = 2026
for instruction in file_data:
    acc = do_instruction(instruction, acc)
print("Part one answer:", acc)