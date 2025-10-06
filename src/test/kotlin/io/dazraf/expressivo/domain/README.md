# Domain Data Types for Tests

This directory contains domain data types used for testing access control and policy evaluation logic.

## Agnostic Types

### `Request<Resource, Operation, Subject, Context>`

A generic data class representing an access request.  
- **resource**: The resource being accessed (generic type).
- **subject**: The entity making the request (generic type, often a `Subject`).
- **operation**: The action or operation being requested (generic type).
- **context**: Additional contextual information (generic type).

### `Subject`

A sealed interface representing the entity making a request.  
- **User**: Represents a user, identified by an ID.
- **Group**: Represents a group, identified by an ID.

### `Action`

An enum representing the possible outcomes of an access control decision.  
- **Undefined**: No decision has been made.
- **Allow**: Access is permitted.
- **Deny**: Access is denied.

### `MyResource`

A data class representing a resource with the following fields:
- **namespace**: The resource's namespace.
- **datatype**: The type of the resource.
- **tag**: An optional tag for the resource.
- **name**: The name of the resource.

Practically, this could be any type that an application would use to represent its resources. 

## Specialised Types

### `MyResource`
A concrete implementation of a resource with specific coordinates for resources in a hypothetical application

