"""
Python example of the Protype Design patter
It's the same example seen in factory mathod
Mean: data interface
LogisticManager: register prototype then use the common method "plan_delivery"
"""

import copy
import types
class Mean:

    def __init__(self, name, sound, load):
        self.name = name
        self.sound = sound
        self.load = load

    def deliver(self):
        print(f"{self.name} [{id(self)}] -> viaggio: {self.sound} | carico: {self.load}")

    def travel(self):
        print("travelling...")

    def clone(self) -> Mean:
        return copy.deepcopy(self)

class LogisitcManager:
    def __init__(self):
        self._catalogue: dict[str, Mean] = {}

    def register_proto(self, k: str, m: Mean):
        self._catalogue[k] = m

    def plan_delivery(self, k, product):
        mean = self._catalogue[k].clone()
        mean.load.append(product)
        mean.travel()
        mean.deliver()

if __name__ == "__main__":
    logistic = LogisitcManager()

    van_proto = Mean("Van", "viuuum", ["Cart"])
    ship_proto = Mean("Ship", "tuuum tuuum", ["Radar"])

    # runtime definition of a class method
    def air_delivery(self):
        print(f"{self.name} [{id(self)}] -> sgancio pacco con paracadute!")


    drone_proto = Mean("Drone", "bzzz", ["GPS"])
    drone_proto.deliver = types.MethodType(air_delivery, drone_proto)

    logistic.register_proto("street", van_proto)
    logistic.register_proto("water", ship_proto)
    logistic.register_proto("air", drone_proto)


    print()
    logistic.plan_delivery("street", "Books")
    print()
    logistic.plan_delivery("water", "Fruit")
    print()
    logistic.plan_delivery("air", "Meds")
    
    # print(drone_proto.__dir__())