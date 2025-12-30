package com.rag.springai_rag.rag;

import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class RandomDataLoader {

    private static final Logger log = LoggerFactory.getLogger(RandomDataLoader.class);

    private final VectorStore vectorStore;

    public RandomDataLoader(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    @PostConstruct
    public void loadRandomSentences() {
        List<String> sentences = seedSentences();

        List<Document> documents = sentences.stream().map(Document::new).toList();
//        vectorStore.add(documents); // uncomment it for testing random data test

        // Try a list of likely method names on VectorStore to persist texts. We use reflection
        // to avoid compile-time dependency on a specific VectorStore API shape.
//        String[] tryMethods = new String[]{"addAll", "add", "addTexts", "upsert", "store", "storeAll", "saveAll"};
//
//        boolean persisted = false;
//        for (String methodName : tryMethods) {
//            try {
//                Method m = findMethod(methodName);
//                if (m == null) continue;
//
//                Class<?>[] params = m.getParameterTypes();
//                if (params.length == 1) {
//                    Class<?> p = params[0];
//                    if (Collection.class.isAssignableFrom(p)) {
//                        m.setAccessible(true);
//                        m.invoke(vectorStore, sentences);
//                        log.info("Persisted {} sentences using {}(Collection)", sentences.size(), methodName);
//                        persisted = true;
//                        break;
//                    } else if (p.isArray() && p.getComponentType().equals(String.class)) {
//                        m.setAccessible(true);
//                        m.invoke(vectorStore, new Object[]{sentences.toArray(new String[0])});
//                        log.info("Persisted {} sentences using {}(String[])", sentences.size(), methodName);
//                        persisted = true;
//                        break;
//                    } else if (p.equals(String.class)) {
//                        // Fall back to invoking repeatedly
//                        m.setAccessible(true);
//                        for (String s : sentences) {
//                            m.invoke(vectorStore, s);
//                        }
//                        log.info("Persisted {} sentences using repeated {}(String)", sentences.size(), methodName);
//                        persisted = true;
//                        break;
//                    }
//                }
//                // try methods with (Collection, Map) etc. - simplistic approach above is usually enough
//            } catch (Exception e) {
//                log.debug("Method {} exists but invocation failed: {}", methodName, e.getMessage());
//            }
//        }
//
//        if (!persisted) {
//            log.warn("Could not persist sentences — no supported VectorStore write method found. Methods attempted: {}", (Object) tryMethods);
//        }
    }

    private Method findMethod(String name) {
        for (Method m : vectorStore.getClass().getMethods()) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    private List<String> seedSentences() {
        List<String> s = new ArrayList<>();

        s.add("Artificial intelligence is transforming fintech by improving risk assessment and fraud detection.");
        s.add("Machine learning models are used for algorithmic trading and portfolio optimization.");
        s.add("NLP techniques help analyze earnings calls and financial news for sentiment.");
        s.add("Transformer architectures power modern language models used in customer support bots.");
        s.add("Generative AI can produce synthetic financial reports for testing and simulations.");
        s.add("Model explainability is critical in regulated finance environments.");
        s.add("Federated learning helps banks train models on customer data without moving it.");
        s.add("Edge AI enables low-latency fraud detection on mobile devices.");
        s.add("Quantum computing promises speed-ups for certain optimization tasks in finance.");
        s.add("AutoML tools accelerate model development and hyperparameter tuning.");
        s.add("Anomaly detection is used to spot suspicious transactions in real time.");
        s.add("Graph neural networks model relationships between entities for AML use cases.");
        s.add("Reinforcement learning is explored for optimal trade execution strategies.");
        s.add("Explainable AI frameworks help auditors understand model decisions.");
        s.add("Data quality and lineage are foundational for trustworthy ML in finance.");
        s.add("APIs make it easy to integrate large language models into enterprise workflows.");
        s.add("Cloud-native ML platforms simplify model deployment and scaling.");
        s.add("Secure enclaves and differential privacy protect sensitive financial data.");
        s.add("Predictive analytics forecasts customer churn and lifetime value.");
        s.add("Microservices architectures support modular ML inference at scale.");
        s.add("AI ops streamline model monitoring and automated retraining.");
        s.add("Attention mechanisms let models focus on the most relevant inputs.");
        s.add("Backtesting ensures trading strategies perform under historical market conditions.");
        s.add("Risk parity and mean-variance optimization are classic portfolio techniques.");
        s.add("Tokenization of assets enables new liquidity models on the blockchain.");
        s.add("Smart contracts can automate settlement and compliance checks.");
        s.add("Real-time streaming analytics powers fraud prevention systems.");
        s.add("Synthetic data generation helps create diverse training datasets.");
        s.add("Transfer learning reduces the data needed for domain-specific models.");
        s.add("Zero-shot learning enables models to generalize to unseen tasks.");
        s.add("Model governance frameworks document model purpose, owners, and metrics.");
        s.add("Latency optimization is crucial for high-frequency trading systems.");
        s.add("Batch and online learning address different operational needs.");
        s.add("Cloud cost optimization is important for large-scale ML workloads.");
        s.add("Feature stores provide reusable, versioned feature data for models.");
        s.add("Data augmentation techniques improve model robustness.");
        s.add("Continuous evaluation detects model drift over time.");
        s.add("Kubernetes is widely used to orchestrate model serving infrastructure.");
        s.add("Payment fraud detection benefits from ensemble models combining rules and ML.");
        s.add("Customer identity verification uses biometrics and document OCR backed by AI.");
        s.add("RegTech solutions use AI to automate compliance and reporting tasks.");
        s.add("Natural language understanding helps extract insights from financial documents.");
        s.add("Speech-to-text systems transcribe investor calls for downstream analysis.");
        s.add("Optical character recognition accelerates invoice processing in accounting.");
        s.add("Data governance policies manage access to sensitive financial datasets.");
        s.add("Privacy-preserving ML enables building models while minimizing PII exposure.");
        s.add("Hybrid human-AI workflows combine analyst expertise with model predictions.");
        s.add("Scalable feature engineering pipelines prepare data for production models.");

        // Duplicate with small variations to increase dataset size
        int base = s.size();
        for (int i = 0; i < 30; i++) {
            s.add(s.get(i % base) + " [augmented " + (i + 1) + "]");
        }

        return s;
    }

}
