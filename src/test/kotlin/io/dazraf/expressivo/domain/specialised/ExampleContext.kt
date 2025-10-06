package io.dazraf.expressivo.domain.specialised

import io.dazraf.expressivo.domain.agnostic.Request

data class ExampleContext(
    val request: Request<ExampleResource, ExampleOperation>,
    val userGroupsLookup: (String) -> List<String>
)