import networkx as nx


def get_file_data(file_name):
    f = open(file_name)
    data = []
    for line in f:
        data.append(line.rstrip())
    return data


lines = get_file_data("input_file")
full_graph = nx.Graph()
for line in lines:
    origin, connections = line.split('-')
    connections = connections.split(',')
    for c in connections:
        full_graph.add_edge(origin, c)
print("Part one answer:", nx.center(full_graph)[0])

pos1 = 47 + 30j
pos2 = 29 + 59j
pos3 = 56 + 35j

distance_from_point1 = len(nx.shortest_path(full_graph, source='1', target='2026')) - 1
distance_from_point2 = len(nx.shortest_path(full_graph, source='2', target='2026')) - 1
distance_from_point3 = len(nx.shortest_path(full_graph, source='3', target='2026')) - 1


set1 = set()
for x in range(distance_from_point1 + 1):
    y = distance_from_point1 - x
    set1.add(pos1 + x + y*1j)
    set1.add(pos1 + x - y*1j)
    set1.add(pos1 - x + y*1j)
    set1.add(pos1 - x - y*1j)

set2 = set()
for x in range(distance_from_point2 + 1):
    y = distance_from_point2 - x
    set2.add(pos2 + x + y*1j)
    set2.add(pos2 + x - y*1j)
    set2.add(pos2 - x + y*1j)
    set2.add(pos2 - x - y*1j)

set3 = set()
for x in range(distance_from_point3 + 1):
    y = distance_from_point3 - x
    set3.add(pos3 + x + y*1j)
    set3.add(pos3 + x - y*1j)
    set3.add(pos3 - x + y*1j)
    set3.add(pos3 - x - y*1j)

# one of these is your answer ... which one? idk .. try them all
print("Part two possible answers:")
print(set.intersection(set1, set2, set3))
