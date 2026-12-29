# 🚀 Apache Kafka Playground

![Apache Kafka 4.1.2](https://img.shields.io/badge/Apache%20Kafka-4.1.2-231F20?style=flat-square&logo=apachekafka&logoColor=white)
![KRaft](https://img.shields.io/badge/KRaft-Enabled-6DB33F?style=flat-square)
![Java 21](https://img.shields.io/badge/Java-21-E76F00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![Spring Kafka](https://img.shields.io/badge/Spring%20Kafka-6DB33F?style=flat-square&logo=spring&logoColor=white)
![Docker Compose](https://img.shields.io/badge/Docker%20Compose-2496ED?style=flat-square&logo=docker&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=flat-square&logo=apachemaven&logoColor=white)
![Estado](https://img.shields.io/badge/Lab-In%20Progress-F59E0B?style=flat-square)

Proyecto práctico para profundizar en el funcionamiento interno de Apache Kafka mediante configuraciones, pruebas controladas y análisis de su comportamiento. Se utiliza Java 21 y Spring Boot como base para los futuros ejercicios de producción y consumo de mensajes.

## 🛠️ Tecnologías

- Apache Kafka 4.1.2 (KRaft).
- Docker Compose.
- Java 21, Spring Boot, Spring Kafka y Maven (base del proyecto).

## 📚 Evolución del proyecto

| Fase | Contenido | Estado |
| --- | --- | --- |
| 1 — Arquitectura e infraestructura | Broker, controller, KRaft, listeners y almacenamiento persistente. | ✅ Completada |
| 2 — Kafka CLI | Topics, particiones, producción y consumo de mensajes. | ⏳ Pendiente |
| 3 — Producers y consumers | Keys, offsets, consumer groups, commits y rebalances. | ⏳ Pendiente |
| 4 — Replicación y resiliencia | Clúster de varios brokers, leaders, followers, ISR y gestión de fallos. | ⏳ Pendiente |
| 5 — Kafka avanzado | Garantías de entrega, transacciones, retención, rendimiento, seguridad y observabilidad. | ⏳ Pendiente |

## 🏗️ Fase 1 — Arquitectura e infraestructura

Se utiliza un único nodo Kafka en modo combinado (`broker,controller`), sin ZooKeeper, con almacenamiento persistente mediante un volumen Docker. El listener interno permite acceder desde la red Docker y el externo desde Windows mediante `localhost:19092`. Se utiliza PLAINTEXT exclusivamente para el laboratorio local. El nodo único no ofrece alta disponibilidad.

### 🚀 Puesta en marcha

```bash
docker compose up -d
docker compose logs -f kafka
```

La configuración se encuentra en [`docker-compose.yml`](./docker-compose.yml).

### 🔍 Inspección del quorum KRaft

```bash
docker exec kafka-playground /opt/kafka/bin/kafka-metadata-quorum.sh --bootstrap-server localhost:9092 describe --status
```

Se comprobó el funcionamiento del controller activo (`LeaderId: 1`), una época de liderazgo (`LeaderEpoch: 1`), un único miembro con derecho a voto y un high watermark de metadatos de 186. El retraso de seguidores era cero porque no existen otros controllers en el quorum. Estos son resultados observados, no valores fijos.

### 💾 Inspección del almacenamiento físico

```bash
docker exec kafka-playground ls -lah /var/lib/kafka/data
docker exec kafka-playground cat /var/lib/kafka/data/meta.properties
docker exec kafka-playground ls -lah /var/lib/kafka/data/__cluster_metadata-0
```

| Fichero | Función |
| --- | --- |
| `meta.properties` | Identifica el clúster, el nodo y el directorio. |
| `__cluster_metadata-0` | Log persistente de metadatos de KRaft. |
| `.log` | Almacena los registros del segmento. |
| `.index` | Relaciona offsets y posiciones físicas. |
| `.timeindex` | Permite localizar registros mediante timestamps. |

Se confirmó que el `cluster.id` de `meta.properties` coincide con el identificador del quorum y que `node.id=1`. También se comprobó la existencia de segmentos e índices del log de metadatos.

## 👨‍💻 Autor

**Rubén Marín** — [rmarintech](https://github.com/rmarintech)
