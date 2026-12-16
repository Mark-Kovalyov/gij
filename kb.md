# Kubectl

```mermaid
mindmap
  root((kubectl))
    apply
    delete
      statefulset
      pvc
    rollout
      status
```

## (Tutorial)

```mermaid
%%{init: {'theme': 'base', 'themeVariables': {
  'primaryColor': '#264653',
  'primaryTextColor': '#ffffff',
  'primaryBorderColor': '#2a9d8f',
  'lineColor': '#e76f51',
  'secondaryColor': '#e9c46a',
  'tertiaryColor': '#f4a261'
}}}%%

mindmap
  root((Java))
    JVM
      Garbage Collection
      JIT Compiler
    Concurrency
      Threads
      ForkJoinPool
    Frameworks
      Jetty
      Dagger2
```

## FlowChart
```mermaid
flowchart TD
    A[Java]:::blue
    B[JVM]:::green
    C[Concurrency]:::orange

    A --> B
    A --> C

    classDef blue fill:#264653,color:#fff,stroke:#2a9d8f
    classDef green fill:#2a9d8f,color:#fff
    classDef orange fill:#e76f51,color:#fff
```