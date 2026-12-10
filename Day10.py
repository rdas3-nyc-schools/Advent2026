import heapq
from collections import deque


def get_file_data(file_name):
    file_handle = open(file_name)
    file_lines = []
    for line in file_handle:
        file_lines.append(line.rstrip())
    file_handle.close()
    return file_lines


def convert_to_2d_maze(maze):
    maze_grid = []
    for maze_row in maze:
        grid_row = []
        for cell in maze_row:
            grid_row.append(cell)
        maze_grid.append(grid_row)
    return maze_grid


def get_all_start_points(row, row_number):
    start_coordinates = []
    for col_index in range(len(row)):
        if row[col_index] == "@":
            start_coordinates.append((row_number, col_index))
    return start_coordinates


def get_all_end_points(row, row_number):
    end_coordinates = []
    for col_index in range(len(row)):
        if row[col_index] == "S":
            end_coordinates.append((row_number, col_index))
    return end_coordinates


def traverse_maze(current_maze, start, end):
    #                  r        d        l        u
    direction_map = [(0, 1), (-1, 0), (0, -1), (1, 0)]
    routes = []
    visited = {}

    unvisited_nodes = [(start, [start], 0, 0)]  # (current_row, current_col), node_path, score, direction
    while unvisited_nodes:
        (current_row, current_col), node_path, curr_score, curr_dir = unvisited_nodes.pop(0)

        # we are at the goal. update the routes dict to show the path and score to the goal
        if (current_row, current_col) == end:
            routes.append((node_path, curr_score))
            continue

        # we are at a node, check the current score. if we have gotten here in a "better" way, skip
        if (((current_row, current_col), curr_dir) in visited and
                visited[((current_row, current_col), curr_dir)] < curr_score):
            continue

        # update score for this node
        visited[((current_row, current_col), curr_dir)] = curr_score

        # check directions
        for dir_index, (row_change, col_change) in enumerate(direction_map):

            new_row, new_col = current_row + row_change, current_col + col_change
            if current_maze[new_row][new_col] != "#" and (new_row, new_col) not in node_path:
                # same direction
                unvisited_nodes.append(((new_row, new_col),
                                        node_path + [(new_row, new_col)], curr_score + 1, dir_index))  # move forward

    return routes



lines = get_file_data("input_file")
mazes = []
single_maze = []
maze_number = 1
for line in lines:
    if "#" in line:
        single_maze.append(line)
    else:
        maze_number += 1
        mazes.append(single_maze)
        single_maze = []

if single_maze:
    mazes.append(single_maze)

all_mazes = []
for maze in mazes:
    grid = convert_to_2d_maze(maze)
    all_mazes.append(grid)

start_points = []
end_points = []

for maze in all_mazes:
    maze_start_points = []
    maze_end_points = []
    row_number = 0
    for row in maze:
        if "@" in row:
            start_column_points = get_all_start_points(row, row_number)
            maze_start_points.extend(start_column_points)
        if "S" in row:
            end_column_points = get_all_end_points(row, row_number)
            maze_end_points.extend(end_column_points)
        row_number += 1
    start_points.append(maze_start_points)
    end_points.append(maze_end_points)


maze_number = 0
part_one_answer = 1
for maze in all_mazes:
    maze_total = 0
    for i in range(len(start_points[maze_number])):
        answer = traverse_maze(all_mazes[maze_number], start_points[maze_number][i], end_points[maze_number][i])
        maze_total += answer[0][1]
    part_one_answer *= maze_total
    maze_number += 1

print("Part one answer:", part_one_answer)