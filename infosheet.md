<center><h1> Design Patterns - Builder </h1><h3>Summary and Instructions</h3></center>
<br><br><br>


#### The Problem: 
Imagine a complex object, one that can exist in many combinations of many variations. A motorised road vehicle for example. You can break it down into lorries, vans, cars, motorbikes. But what if you want something between a motorbike and a car... say with three wheels but not like a reliant robin, more like a motorbike trike... 

...not only this, you want it it to be a certain colour, length, have a certain wheel size and specific model of engine. 

In a typical case you might need to go ahead and make a whole new class just for this weird case vehicle and for the next weird vehicle, a whole other class. But thats not very dynamic and such a class must already be present and ready for use for the runtime, which is a lot of effort. 

The other option is to have a monster "Vehicle" class where you use constructor overloading to make every possible combination of weird vehicle from every aspect you have available... which for a small class has its place. But for this use case could mean 100's of constructors to write. Which don't forget, any time a new aspect is made availble you have to make sure you make every possible combination of that too. The complexity grows as O(n!). On top of this, any time you create an object you have to fill out a huge constructor mostly full of NULLs and 0's if the object doesnt need it.

#### The Goal:
We want a pattern which allows us to construct compelx objects, step by step. It should produce different types and representations of an object and allow any combination of attributes to be used or ignored; while remaining readable, useable and maintainable. 

Using the example from earlier, imagine a factory. We do not want to have to have a factory for every possible combination of parts available but rather build the vehicle to spec piece by piece as it moves from one step to the next in production. 


#### The How (Simple Builder):
There are only two key classes required for this pattern. A class to represent the final built object and a class to handle the building. We can call these simply `Vehicle` and `VehicleBuilder`. 

Class __Vehicle__ should have a constructor which takes no parameters in but holds variables which represent every possible part the vehicle can have. 

```python
...
 def __init__(self):
    self.colour = None
    self.engine = None
    ...
... 
```

And thats all that this class needs to hold. The final product. 

<br>

Class __VehicleBuilder__ should also have a simple constructor with no parameters and holds a single variable for the "to be produced" vehicle. 

```python
def __init__(self):
    self.vehicle = Vehicle()
```

This same class needs to then also have for each possible part, a method that "installs" the part and returns the new "self". 

```python
def install_engine(self, engine_model: str):
    self.vehicle.engine = engine_model
    return self

def install_wheels(self, num_wheels: int, wheel_diam:int):
    ...
    ...
```

And finally, all builder classes must have a final build() method to actually return the final object.

```python
def build(self) -> Vehicle:
    if not self.vehicle.engine:
        raise ValueError("A Vehicle must have an Engine.")

    built_vehicle = self.vehicle
    self.vehicle = Vehicle()
    return built_vehicle
```
_Note: It is key to return the final state and reset the vehicle back to an empty vehile. Otherwise if you accidentally call build on the same builder or reuse the same builder, it could lead to some interesting object reference issues_

You are now able to create an object to your exact liking as needed on the go without needing it to have its own special class and without a huge constructor! 

```python
motor_trike = (
    VehicleBuilder()
    .install_engine("V12")
    .install_wheels(3, 76)
    .build()
)
```

What do we notice in the case above?: 
- There is no need to pass empty/null/0 into unused parts
- We can dynamically create a vehicle consisting of any possible combination of parts on the fly 
- It is super easy to extend the classes to provide more fucntionality 
- Extending the classes functionality does not break any existing instantiation logic elsewhere in the code base. The objects just won't use that new part.
- When building we dont need to look into the classes, we are provided with suggested methods to call which have names that simulate our intention. `".install_engine"` is incredibly intuitive. 





#### The Better Builder (Director addition):

The "better Builder" has a simple additional abstraction layer. All it is, is essentially an additional seperate class that acts as a "Cookbook". It holds different methods for different "recipies" of chains and allows you to call one method and have the Director call all other subsequent methods in a pre-formatted chain. This saves you a LOT of time when needing to build massive objects that are the same over and over again. 
...
