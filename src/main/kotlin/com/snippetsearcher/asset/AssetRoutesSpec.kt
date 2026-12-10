package com.snippetsearcher.asset

import kotlinx.coroutines.flow.Flow
import org.springframework.core.io.buffer.DataBuffer
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import reactor.core.publisher.Flux

@RequestMapping("/v1/asset")
interface AssetRoutesSpec {
    @GetMapping("/{container}/{key}")
    suspend fun getAsset(@PathVariable container: String, @PathVariable key: String): Flow<DataBuffer>
    @PutMapping("/{container}/{key}")
    suspend fun createAsset(@PathVariable container: String, @PathVariable key: String, @RequestBody value: Flux<DataBuffer>): ResponseEntity<Unit>
    @DeleteMapping("/{container}/{key}")
    suspend fun deleteAsset(@PathVariable container: String, @PathVariable key: String): ResponseEntity<Unit>
}
