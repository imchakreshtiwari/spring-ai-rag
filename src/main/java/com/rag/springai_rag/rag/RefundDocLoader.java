package com.rag.springai_rag.rag;

import jakarta.annotation.PostConstruct;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RefundDocLoader {

    private static final Logger log = LoggerFactory.getLogger(RandomDataLoader.class);

    private final VectorStore vectorStore;

    @Value("classpath:RefundKT.pdf")
    Resource refundPdf;

    public RefundDocLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }


    @PostConstruct
    public void loadPDF() {
        TikaDocumentReader tikaDocumentReader = new TikaDocumentReader(refundPdf);
        List<Document> documents = tikaDocumentReader.get();

        TextSplitter textSplitter =
                TokenTextSplitter.builder().withChunkSize(100).withMaxNumChunks(400).build();

        vectorStore.add(textSplitter.split(documents));
    }

}
