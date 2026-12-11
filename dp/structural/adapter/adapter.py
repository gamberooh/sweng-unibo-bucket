"""
Adapter design patter with multiple inheritance
"""

from abc import ABC, abstractmethod

class EuropeanPlug(ABC):
    @abstractmethod
    def provide220V(self):
        pass

class AmericanDevice:
    def provide110V(self):
        print("[provided volts] 110V")

class VoltageAdapter(EuropeanPlug, AmericanDevice):
    def provide220V(self):
        self.provide110V()

if __name__ == "__main__":
    plug: EuropeanPlug = VoltageAdapter()
    plug.provide220V()