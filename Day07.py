import z3

def get_file_data(file_name):
    f = open(file_name)
    data = []
    for line in f:
        data.append(line.rstrip())
    return data

def parse_location_info(s):
    locations = []

    for line in s:
        parts = line.split()

        if 'is at' in line:
            origin, _, _, position = parts
            x, y = int(position.split(',')[0]), int (position.split(',')[1])
            locations.append(('fixed', origin, x, y))
        elif 'is between' in line:
            origin, _, _, first_location, _, second_location = parts
            locations.append(('between', origin, first_location, second_location))
        else:
            origin, _, position, _, from_location = parts
            change_x, change_y = int(position.split(',')[0]), int(position.split(',')[1])
            locations.append(('delta', origin, from_location, change_x, change_y))

    return locations


def find_location(locations, target):
    locations = parse_location_info(locations)
    equations = z3.Solver()

    for location_info in locations:
        location_type = location_info[0]

        if location_type == 'fixed':
            _, loc, x, y = location_info
            x_variable, y_variable = (z3.Real(loc+'_x'), z3.Real(loc+'_y'))
            equations.add(x_variable == x)
            equations.add(y_variable == y)

        elif location_type == 'delta':
            _, origin, from_location, change_x, change_y = location_info
            x_variable1, y_variable1 = (z3.Real(origin+'_x'), z3.Real(origin+'_y'))
            x_variable2, y_variable2 = (z3.Real(from_location+'_x'), z3.Real(from_location+'_y'))
            equations.add(x_variable1 == x_variable2 + change_x)
            equations.add(y_variable1 == y_variable2 + change_y)

        elif location_type == 'between':
            _, origin, first_location, second_location = location_info
            origin_x, origin_y = (z3.Real(origin+'_x'), z3.Real(origin+'_y'))
            first_x, first_y = (z3.Real(first_location+'_x'), z3.Real(first_location+'_y'))
            second_x, second_y = (z3.Real(second_location+'_x'), z3.Real(second_location+'_y'))
            equations.add(origin_x == (first_x + second_x) / 2)
            equations.add(origin_y == (first_y + second_y) / 2)

    assert(z3.sat == equations.check())

    x, y = (z3.Real(target+'_x'), z3.Real(target+'_y'))
    x = equations.model()[x]
    y = equations.model()[y]

    answer = str(x) + "," + str(y)
    return answer

all_locations = get_file_data("input_file")
part_one = find_location(all_locations, "SHOVEL")
part_two = find_location(all_locations, "X")
print("Part one answer:", part_one)
print("Part two answer:", part_two)