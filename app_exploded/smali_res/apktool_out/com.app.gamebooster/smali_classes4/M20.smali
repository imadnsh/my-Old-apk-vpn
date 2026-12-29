.class public final LM20;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lqf2;
.implements Ljava/lang/Cloneable;


# static fields
.field public static final c:LM20;


# instance fields
.field public a:Ljava/util/List;

.field public final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LM20;

    invoke-direct {v0}, LM20;-><init>()V

    sput-object v0, LM20;->c:LM20;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, LM20;->a:Ljava/util/List;

    iput-object v0, p0, LM20;->b:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final a()LM20;
    .locals 2

    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LM20;
    :try_end_0
    .catch Ljava/lang/CloneNotSupportedException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, Ljava/lang/AssertionError;

    invoke-direct {v1, v0}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v1
.end method

.method public final b(Ljava/lang/Class;Z)Z
    .locals 2

    const/4 v0, 0x1

    if-nez p2, :cond_1

    const-class v1, Ljava/lang/Enum;

    invoke-virtual {v1, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-nez v1, :cond_1

    sget-object v1, LNF1;->a:LeM;

    invoke-virtual {p1}, Ljava/lang/Class;->getModifiers()I

    move-result v1

    invoke-static {v1}, Ljava/lang/reflect/Modifier;->isStatic(I)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Class;->isAnonymousClass()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Class;->isLocalClass()Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    return v0

    :cond_1
    if-eqz p2, :cond_2

    iget-object p2, p0, LM20;->a:Ljava/util/List;

    goto :goto_0

    :cond_2
    iget-object p2, p0, LM20;->b:Ljava/util/List;

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/crossplatform/SerializationExclusionStrategy;

    invoke-virtual {v1, p1}, Lcom/adapty/internal/crossplatform/SerializationExclusionStrategy;->shouldSkipClass(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_3

    return v0

    :cond_4
    const/4 p1, 0x0

    return p1
.end method

.method public final bridge synthetic clone()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LM20;->a()LM20;

    move-result-object v0

    return-object v0
.end method

.method public final create(LTi0;LRg2;)Lpf2;
    .locals 8

    invoke-virtual {p2}, LRg2;->getRawType()Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, LM20;->b(Ljava/lang/Class;Z)Z

    move-result v5

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, LM20;->b(Ljava/lang/Class;Z)Z

    move-result v4

    if-nez v5, :cond_0

    if-nez v4, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v2, LL20;

    move-object v3, p0

    move-object v6, p1

    move-object v7, p2

    invoke-direct/range {v2 .. v7}, LL20;-><init>(LM20;ZZLTi0;LRg2;)V

    return-object v2
.end method
