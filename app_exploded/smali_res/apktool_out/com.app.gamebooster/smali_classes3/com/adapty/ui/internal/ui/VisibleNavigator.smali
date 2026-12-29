.class public final Lcom/adapty/ui/internal/ui/VisibleNavigator;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0013\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u0080\u0008\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\u0008\u001a\u00020\t\u0012\u0008\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\tH\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J=\u0010\u0019\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0008\u001a\u00020\t2\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\t2\u0008\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000c\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0010\u0010\u0011R\u0011\u0010\u0008\u001a\u00020\t\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0008\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0013\u0010\r\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/VisibleNavigator;",
        "",
        "navId",
        "",
        "config",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
        "entry",
        "Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "isClosing",
        "",
        "closingKey",
        "(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;)V",
        "getClosingKey",
        "()Ljava/lang/String;",
        "getConfig",
        "()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
        "getEntry",
        "()Lcom/adapty/ui/internal/ui/NavigationEntry;",
        "()Z",
        "getNavId",
        "component1",
        "component2",
        "component3",
        "component4",
        "component5",
        "copy",
        "equals",
        "other",
        "hashCode",
        "",
        "toString",
        "adapty-ui_release"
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
.field private final closingKey:Ljava/lang/String;

.field private final config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

.field private final entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

.field private final isClosing:Z

.field private final navId:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;)V
    .locals 1

    const-string v0, "navId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "entry"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->navId:Ljava/lang/String;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iput-boolean p4, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->isClosing:Z

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->closingKey:Ljava/lang/String;

    return-void
.end method

.method public static synthetic copy$default(Lcom/adapty/ui/internal/ui/VisibleNavigator;Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;ILjava/lang/Object;)Lcom/adapty/ui/internal/ui/VisibleNavigator;
    .locals 0

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    iget-object p1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->navId:Ljava/lang/String;

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    iget-object p3, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    iget-boolean p4, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->isClosing:Z

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    iget-object p5, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->closingKey:Ljava/lang/String;

    :cond_4
    move p6, p4

    move-object p7, p5

    move-object p4, p2

    move-object p5, p3

    move-object p2, p0

    move-object p3, p1

    invoke-virtual/range {p2 .. p7}, Lcom/adapty/ui/internal/ui/VisibleNavigator;->copy(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;)Lcom/adapty/ui/internal/ui/VisibleNavigator;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->navId:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    return-object v0
.end method

.method public final component3()Lcom/adapty/ui/internal/ui/NavigationEntry;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    return-object v0
.end method

.method public final component4()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->isClosing:Z

    return v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->closingKey:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;)Lcom/adapty/ui/internal/ui/VisibleNavigator;
    .locals 7

    const-string v0, "navId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "entry"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/ui/VisibleNavigator;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    move-object v6, p5

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/VisibleNavigator;-><init>(Ljava/lang/String;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;Lcom/adapty/ui/internal/ui/NavigationEntry;ZLjava/lang/String;)V

    return-object v1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/adapty/ui/internal/ui/VisibleNavigator;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/adapty/ui/internal/ui/VisibleNavigator;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->navId:Ljava/lang/String;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/VisibleNavigator;->navId:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/VisibleNavigator;->config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-object v3, p1, Lcom/adapty/ui/internal/ui/VisibleNavigator;->entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-boolean v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->isClosing:Z

    iget-boolean v3, p1, Lcom/adapty/ui/internal/ui/VisibleNavigator;->isClosing:Z

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->closingKey:Ljava/lang/String;

    iget-object p1, p1, Lcom/adapty/ui/internal/ui/VisibleNavigator;->closingKey:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getClosingKey()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->closingKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    return-object v0
.end method

.method public final getEntry()Lcom/adapty/ui/internal/ui/NavigationEntry;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    return-object v0
.end method

.method public final getNavId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->navId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->navId:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/NavigationEntry;->hashCode()I

    move-result v0

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->isClosing:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    :cond_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->closingKey:Ljava/lang/String;

    if-nez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final isClosing()Z
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->isClosing:Z

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 7

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->navId:Ljava/lang/String;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->config:Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->entry:Lcom/adapty/ui/internal/ui/NavigationEntry;

    iget-boolean v3, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->isClosing:Z

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/VisibleNavigator;->closingKey:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "VisibleNavigator(navId="

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", config="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", entry="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", isClosing="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", closingKey="

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-static {v4, v0, v5}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
