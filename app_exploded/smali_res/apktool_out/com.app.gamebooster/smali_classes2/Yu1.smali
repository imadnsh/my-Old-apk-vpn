.class public final LYu1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LYu1;


# instance fields
.field public final a:LQ71;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LYu1;

    invoke-direct {v0}, LYu1;-><init>()V

    sput-object v0, LYu1;->c:LYu1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, LYu1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v0, LQ71;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LQ71;-><init>(I)V

    iput-object v0, p0, LYu1;->a:LQ71;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)LoM1;
    .locals 9

    const-string v0, "messageType"

    invoke-static {p1, v0}, Lny0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LYu1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LoM1;

    if-nez v1, :cond_a

    iget-object v1, p0, LYu1;->a:LQ71;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    const-class v2, Lcom/google/protobuf/e;

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Lcom/google/protobuf/i;->a:Ljava/lang/Class;

    if-eqz v3, :cond_1

    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Message classes must extend GeneratedMessageV3 or GeneratedMessageLite"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iget-object v1, v1, LQ71;->a:Ljava/lang/Object;

    check-cast v1, LuV0;

    invoke-virtual {v1, p1}, LuV0;->a(Ljava/lang/Class;)Ljy1;

    move-result-object v3

    iget v1, v3, Ljy1;->d:I

    iget-object v4, v3, Ljy1;->a:LZZ0;

    const/4 v5, 0x2

    and-int/2addr v1, v5

    const-string v6, "Protobuf runtime is not correctly loaded."

    if-ne v1, v5, :cond_4

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Lcom/google/protobuf/i;->c:Lcom/google/protobuf/m;

    sget-object v2, Ld50;->a:La50;

    new-instance v3, Lcom/google/protobuf/h;

    invoke-direct {v3, v1, v2, v4}, Lcom/google/protobuf/h;-><init>(Lcom/google/protobuf/k;La50;LZZ0;)V

    goto/16 :goto_1

    :cond_2
    sget-object v1, Lcom/google/protobuf/i;->b:Lcom/google/protobuf/k;

    sget-object v2, Ld50;->b:La50;

    if-eqz v2, :cond_3

    new-instance v3, Lcom/google/protobuf/h;

    invoke-direct {v3, v1, v2, v4}, Lcom/google/protobuf/h;-><init>(Lcom/google/protobuf/k;La50;LZZ0;)V

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_6

    invoke-virtual {v3}, Ljy1;->a()I

    move-result v1

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    if-eq v1, v2, :cond_5

    sget-object v4, LH81;->b:LE81;

    sget-object v5, LeP0;->b:LcP0;

    sget-object v6, Lcom/google/protobuf/i;->c:Lcom/google/protobuf/m;

    sget-object v7, Ld50;->a:La50;

    sget-object v8, LWV0;->b:LTV0;

    invoke-static/range {v3 .. v8}, Lcom/google/protobuf/g;->B(Ljy1;LE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)Lcom/google/protobuf/g;

    move-result-object v3

    goto :goto_1

    :cond_5
    sget-object v4, LH81;->b:LE81;

    sget-object v5, LeP0;->b:LcP0;

    sget-object v6, Lcom/google/protobuf/i;->c:Lcom/google/protobuf/m;

    const/4 v7, 0x0

    sget-object v8, LWV0;->b:LTV0;

    invoke-static/range {v3 .. v8}, Lcom/google/protobuf/g;->B(Ljy1;LE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)Lcom/google/protobuf/g;

    move-result-object v3

    goto :goto_1

    :cond_6
    invoke-virtual {v3}, Ljy1;->a()I

    move-result v1

    invoke-static {v1}, LLz;->A(I)I

    move-result v1

    if-eq v1, v2, :cond_8

    sget-object v4, LH81;->a:LE81;

    sget-object v5, LeP0;->a:LaP0;

    move-object v1, v6

    sget-object v6, Lcom/google/protobuf/i;->b:Lcom/google/protobuf/k;

    sget-object v7, Ld50;->b:La50;

    if-eqz v7, :cond_7

    sget-object v8, LWV0;->a:LTV0;

    invoke-static/range {v3 .. v8}, Lcom/google/protobuf/g;->B(Ljy1;LE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)Lcom/google/protobuf/g;

    move-result-object v3

    goto :goto_1

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    sget-object v4, LH81;->a:LE81;

    sget-object v5, LeP0;->a:LaP0;

    sget-object v6, Lcom/google/protobuf/i;->b:Lcom/google/protobuf/k;

    const/4 v7, 0x0

    sget-object v8, LWV0;->a:LTV0;

    invoke-static/range {v3 .. v8}, Lcom/google/protobuf/g;->B(Ljy1;LE81;LeP0;Lcom/google/protobuf/k;La50;LTV0;)Lcom/google/protobuf/g;

    move-result-object v3

    :goto_1
    invoke-virtual {v0, p1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LoM1;

    if-eqz p1, :cond_9

    return-object p1

    :cond_9
    return-object v3

    :cond_a
    return-object v1
.end method

.method public final b(Ljava/lang/Object;)LoM1;
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p0, p1}, LYu1;->a(Ljava/lang/Class;)LoM1;

    move-result-object p1

    return-object p1
.end method
