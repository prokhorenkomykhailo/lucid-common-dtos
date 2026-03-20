# Topic Intelligence Event Contracts (Day 1 Freeze)

## Scope
This document freezes payload contracts for:
- `ai-topic-drafts`
- `ai-topic-refined`
- `ai-topic-metadata`
- `topic-visibility`
- Step 6 update events (emitted on `ai-topic-metadata`)

Canonical Java DTO package:
- `com.lucid.automation.common.dto.topic`

## Compatibility Rules
- Producers must publish the canonical DTOs from `lucid-common-dtos`.
- Consumers must deserialize using `com.lucid.automation.common.dto.topic` trusted package.
- Unknown fields are allowed (`@JsonIgnoreProperties(ignoreUnknown = true)`) for forward compatibility.
- Existing required fields listed below must remain stable.

## 1) ai-topic-drafts
DTO: `TopicClusterDraftEvent`

Required root fields:
- `eventId`
- `workspaceId`
- `batchId`
- `clusterCount`
- `providerId`
- `promptVersion`
- `createdAt`
- `clusters[]`

Cluster item DTO: `TopicClusterDraft`
Required cluster fields:
- `clusterId`
- `messageIds[]`
- `draftTitle`
- `participants[]`
- `channel`
- `threadId`

```json
{
  "eventId": "uuid",
  "workspaceId": "ws-1",
  "batchId": "ws-1:batch_1",
  "clusterCount": 2,
  "providerId": "geminiProvider",
  "promptVersion": "v1",
  "createdAt": "2026-03-06T00:00:00Z",
  "metadata": {"csvPath": "..."},
  "clusters": [
    {
      "clusterId": "cluster_001",
      "messageIds": ["m1", "m2"],
      "draftTitle": "Campaign planning",
      "participants": ["Devon", "Sam"],
      "channel": "#campaign-briefs",
      "threadId": "thread_001"
    }
  ]
}
```

## 2) ai-topic-refined
DTO: `TopicClusterRefinedEvent`

Required root fields:
- `eventId`
- `workspaceId`
- `batchId`
- `providerId`
- `promptVersion`
- `createdAt`
- `clusterCount`
- `clusters[]`

Cluster item DTO: `TopicClusterRefined`
Required cluster fields:
- `clusterId`
- `draftTitle`
- `channel`
- `threadId`
- `participants[]`
- `messageIds[]`
- `similarityScore` (nullable)

```json
{
  "eventId": "uuid",
  "workspaceId": "ws-1",
  "batchId": "ws-1:batch_1",
  "providerId": "geminiProvider",
  "promptVersion": "v1",
  "createdAt": "2026-03-06T00:00:00Z",
  "clusterCount": 2,
  "metadata": {"mergeThreshold": 0.85},
  "clusters": [
    {
      "clusterId": "cluster_001",
      "draftTitle": "Campaign planning",
      "channel": "#campaign-briefs",
      "threadId": "thread_001",
      "participants": ["Devon", "Sam"],
      "messageIds": ["m1", "m2"],
      "similarityScore": 0.91
    }
  ]
}
```

## 3) ai-topic-metadata
DTO: `TopicMetadataEvent`

Required root fields:
- `eventId`
- `createdAt`
- `workspaceId`
- `batchId`
- `clusterId`
- `topicId`
- `tenantId`
- `tenantSchema`
- `providerId`
- `promptVersion`
- `messageIds[]`
- `topic`

Topic DTO: `TopicMetadata`
Required topic fields:
- `title`
- `summary`
- `externalParty` (nullable)
- `participants[]`
- `actionItems[]`
- `urgency`
- `deadline` (nullable)
- `status`
- `channel`
- `tags[]`

Action item DTO: `TopicActionItem`
Required action-item fields:
- `task`
- `owner`
- `ownerUserId` (nullable)
- `ownerEmail` (nullable)
- `dueDate` (nullable)
- `status`
- `priority`

```json
{
  "eventId": "uuid",
  "createdAt": "2026-03-06T00:00:00Z",
  "workspaceId": "ws-1",
  "batchId": "ws-1:batch_1",
  "clusterId": "cluster_001",
  "topicId": "topic_uuid",
  "tenantId": "tenant-1",
  "tenantSchema": "tenant_demo",
  "providerId": "geminiProvider",
  "promptVersion": "v3",
  "messageIds": ["m1", "m2"],
  "metadata": {"source": "step3"},
  "topic": {
    "title": "EcoBloom campaign kickoff",
    "summary": "Team aligned on timeline and ownership.",
    "externalParty": "EcoBloom",
    "priority": "high",
    "reason": "Timeline risk",
    "suggestedAction": "Confirm owners",
    "situation": "Kickoff completed",
    "impact": "Delivery timeline depends on approvals",
    "proposedSolution": "Weekly checkpoints",
    "decisionNeeded": "Approve execution plan",
    "participants": ["Devon", "Sam"],
    "actionItems": [
      {
        "task": "Send final timeline",
        "owner": "Devon",
        "ownerUserId": "U001",
        "ownerEmail": null,
        "dueDate": "2026-03-10",
        "status": "pending",
        "priority": "high"
      }
    ],
    "urgency": "high",
    "deadline": "2026-03-20",
    "status": "open",
    "channel": "#campaign-briefs",
    "tags": ["campaign", "timeline"]
  }
}
```

## 4) topic-visibility
DTO: `TopicVisibilityEvent`

Required fields:
- `eventId`
- `createdAt`
- `workspaceId`
- `tenantId`
- `tenantSchema`
- `userId`
- `topicIds[]`
- `batchIds[]`
- `channels[]`
- `rule`

```json
{
  "eventId": "uuid",
  "createdAt": "2026-03-06T00:00:00Z",
  "workspaceId": "ws-1",
  "tenantId": "tenant-1",
  "tenantSchema": "tenant_demo",
  "userId": "U001",
  "topicIds": ["topic_1", "topic_2"],
  "batchIds": ["ws-1:batch_1"],
  "channels": ["#campaign-briefs"],
  "rule": "OWNER_OPEN_ACTION_AND_CHANNEL_MEMBERSHIP"
}
```

## 5) Step 6 update events (on ai-topic-metadata)
Step 6 uses `TopicMetadataEvent` and writes Step 6 decision details into `metadata`.

Required Step 6 metadata keys:
- `step`: `"step6"`
- `action`: `"create" | "update"`
- `decisionPath`: `"thread_fast_path" | "semantic_similarity_path" | "semantic_similarity_belongs_blocked" | ...`
- `decisionPathCategory`
- `similarityThreshold`
- `similaritySearch` object
- `metadataRegeneratedOnUpdate` (boolean)
- `embeddingRecalculatedAfterUpdate` (boolean)
- `embeddingPersistedAfterUpdate` (boolean)

Required `similaritySearch` keys:
- `executed`
- `topK`
- `threshold`
- `candidates[]` where each item includes:
  - `topicId`
  - `score`
  - `selected`
  - `selectionReason`

```json
{
  "metadata": {
    "step": "step6",
    "action": "update",
    "decisionPath": "semantic_similarity_path",
    "decisionPathCategory": "semantic_similarity_path",
    "similarityThreshold": 0.85,
    "similaritySearch": {
      "executed": true,
      "topK": 5,
      "threshold": 0.85,
      "candidates": [
        {
          "topicId": "topic_1",
          "score": 0.91,
          "selected": true,
          "selectionReason": "best_score_and_channel_match"
        },
        {
          "topicId": "topic_2",
          "score": 0.74,
          "selected": false,
          "selectionReason": "rejected_below_threshold"
        }
      ]
    },
    "metadataRegeneratedOnUpdate": true,
    "embeddingRecalculatedAfterUpdate": true,
    "embeddingPersistedAfterUpdate": true
  }
}
```
