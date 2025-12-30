package com.rag.springai_rag.config;

import java.net.URI;
import java.net.http.HttpClient;

import io.qdrant.client.QdrantClient;
import io.qdrant.client.QdrantGrpcClient;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.embedding.TokenCountBatchingStrategy;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.qdrant.QdrantVectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class QuadrantVectorStoreClient {

//    @Bean
//    public QdrantClient qdrantClient() {
//        QdrantGrpcClient.Builder grpcClientBuilder =
//                QdrantGrpcClient.newBuilder(
//                        "localhost",
//                        6334,
//            true);
//        grpcClientBuilder.withApiKey("<QDRANT_API_KEY>");
//
//        return new QdrantClient(grpcClientBuilder.build());
//    }

//    @Bean
//    public VectorStore vectorStore(QdrantClient qdrantClient, EmbeddingModel embeddingModel) {
//        return QdrantVectorStore.builder(qdrantClient, embeddingModel)
//                .collectionName("shubham")     // Optional: defaults to "vector_store"
//                .initializeSchema(true)                  // Optional: defaults to false
//                .batchingStrategy(new TokenCountBatchingStrategy()) // Optional: defaults to TokenCountBatchingStrategy
//                .build();
//    }

    // This can be any EmbeddingModel implementation
//    @Bean
//    public EmbeddingModel embeddingModel() {
//        return new OpenAiEmbeddingModel(new OpenAiApi(System.getenv("OPENAI_API_KEY")));
//    }

}
