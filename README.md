# Solaris Vitamins

A Java console application for ordering a vitamin with customisations.

Requires JDK 17 or newer.

## Features

- Choose a vitamin: Vitamin C, Vitamin D3 or Multivitamin
- Add boosters: Zinc, Iron, Calcium (Iron and Calcium cannot be combined)
- Choose pack size: Small, Medium, Large
- Undo the last change
- Place or cancel the order
- Pay by card or cash (with change)
- Receipt with order number and date
- Place another order

## Design patterns

| Type | Pattern | Classes |
|------|---------|---------|
| Creational | Factory Method | `VitaminFactory`, `VitaminCFactory`, `VitaminD3Factory`, `MultivitaminFactory` |
| Structural | Decorator | `BoosterDecorator`, `ZincBooster`, `IronBooster`, `CalciumBooster` |
| Behavioural | Command | `Command`, `CommandHistory`, `AddBoosterCommand`, `SetPackSizeCommand` |

## Class diagram

`src/resources/class_diagram_20045_20044_20053.png`
