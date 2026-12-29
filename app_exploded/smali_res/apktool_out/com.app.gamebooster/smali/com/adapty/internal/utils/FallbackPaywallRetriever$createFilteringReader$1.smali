.class public final Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;
.super LpC0;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/utils/FallbackPaywallRetriever;->createFilteringReader(Ljava/io/Reader;Ljava/lang/String;Ljava/lang/String;)LpC0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u000e*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0004J\u000f\u0010\u0008\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0004J\u000f\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0019\u0010\u0004R\"\u0010\u001a\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u0012\"\u0004\u0008\u001d\u0010\u001eR\"\u0010\u001f\u001a\u00020\r8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010 \u001a\u0004\u0008!\u0010\u000f\"\u0004\u0008\"\u0010#\u00a8\u0006$"
    }
    d2 = {
        "com/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1",
        "LpC0;",
        "LTi2;",
        "consumeSkippingMode",
        "()V",
        "beginObject",
        "beginArray",
        "endObject",
        "endArray",
        "",
        "nextName",
        "()Ljava/lang/String;",
        "nextString",
        "",
        "nextBoolean",
        "()Z",
        "",
        "nextInt",
        "()I",
        "",
        "nextLong",
        "()J",
        "",
        "nextDouble",
        "()D",
        "nextNull",
        "currentDepth",
        "I",
        "getCurrentDepth",
        "setCurrentDepth",
        "(I)V",
        "skippingMode",
        "Z",
        "getSkippingMode",
        "setSkippingMode",
        "(Z)V",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $nestedName:Ljava/lang/String;

.field final synthetic $topLevelName:Ljava/lang/String;

.field private currentDepth:I

.field private skippingMode:Z


# direct methods
.method public constructor <init>(Ljava/io/Reader;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    iput-object p2, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->$topLevelName:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->$nestedName:Ljava/lang/String;

    invoke-direct {p0, p1}, LpC0;-><init>(Ljava/io/Reader;)V

    return-void
.end method

.method private final consumeSkippingMode()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->skippingMode:Z

    return-void
.end method


# virtual methods
.method public beginArray()V
    .locals 2

    invoke-super {p0}, LpC0;->beginArray()V

    iget v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    iget-boolean v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->skippingMode:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LpC0;->peek()LtC0;

    move-result-object v0

    :goto_0
    sget-object v1, LtC0;->b:LtC0;

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, LpC0;->skipValue()V

    invoke-virtual {p0}, LpC0;->peek()LtC0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->skippingMode:Z

    :cond_1
    return-void
.end method

.method public beginObject()V
    .locals 2

    invoke-super {p0}, LpC0;->beginObject()V

    iget v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    iget-boolean v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->skippingMode:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LpC0;->peek()LtC0;

    move-result-object v0

    :goto_0
    sget-object v1, LtC0;->d:LtC0;

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, LpC0;->skipValue()V

    invoke-virtual {p0}, LpC0;->peek()LtC0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->skippingMode:Z

    :cond_1
    return-void
.end method

.method public endArray()V
    .locals 1

    invoke-super {p0}, LpC0;->endArray()V

    iget v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    return-void
.end method

.method public endObject()V
    .locals 1

    invoke-super {p0}, LpC0;->endObject()V

    iget v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    return-void
.end method

.method public final getCurrentDepth()I
    .locals 1

    iget v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    return v0
.end method

.method public final getSkippingMode()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->skippingMode:Z

    return v0
.end method

.method public nextBoolean()Z
    .locals 1

    invoke-super {p0}, LpC0;->nextBoolean()Z

    move-result v0

    invoke-direct {p0}, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->consumeSkippingMode()V

    return v0
.end method

.method public nextDouble()D
    .locals 2

    invoke-super {p0}, LpC0;->nextDouble()D

    move-result-wide v0

    invoke-direct {p0}, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->consumeSkippingMode()V

    return-wide v0
.end method

.method public nextInt()I
    .locals 1

    invoke-super {p0}, LpC0;->nextInt()I

    move-result v0

    invoke-direct {p0}, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->consumeSkippingMode()V

    return v0
.end method

.method public nextLong()J
    .locals 2

    invoke-super {p0}, LpC0;->nextLong()J

    move-result-wide v0

    invoke-direct {p0}, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->consumeSkippingMode()V

    return-wide v0
.end method

.method public nextName()Ljava/lang/String;
    .locals 4

    invoke-super {p0}, LpC0;->nextName()Ljava/lang/String;

    move-result-object v0

    iget v1, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->$topLevelName:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_0
    iget v1, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    const/4 v3, 0x2

    if-ne v1, v3, :cond_1

    iget-object v1, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->$nestedName:Ljava/lang/String;

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :cond_2
    :goto_0
    iput-boolean v2, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->skippingMode:Z

    const-string v1, "name"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public nextNull()V
    .locals 0

    invoke-super {p0}, LpC0;->nextNull()V

    invoke-direct {p0}, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->consumeSkippingMode()V

    return-void
.end method

.method public nextString()Ljava/lang/String;
    .locals 2

    invoke-super {p0}, LpC0;->nextString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0}, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->consumeSkippingMode()V

    const-string v1, "super.nextString().also { consumeSkippingMode() }"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final setCurrentDepth(I)V
    .locals 0

    iput p1, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->currentDepth:I

    return-void
.end method

.method public final setSkippingMode(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/adapty/internal/utils/FallbackPaywallRetriever$createFilteringReader$1;->skippingMode:Z

    return-void
.end method
