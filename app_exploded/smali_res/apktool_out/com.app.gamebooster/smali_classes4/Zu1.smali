.class public final LZu1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LZu1;


# instance fields
.field public final a:LxZ1;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LZu1;

    invoke-direct {v0}, LZu1;-><init>()V

    sput-object v0, LZu1;->c:LZu1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, LZu1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v0, LxZ1;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LxZ1;-><init>(I)V

    iput-object v0, p0, LZu1;->a:LxZ1;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)LpM1;
    .locals 9

    const-string v0, "messageType"

    invoke-static {p1, v0}, Lpy0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LZu1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LpM1;

    if-nez v1, :cond_c

    iget-object v1, p0, LZu1;->a:LxZ1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Landroidx/datastore/preferences/protobuf/i;->a:Ljava/lang/Class;

    const-class v2, Landroidx/datastore/preferences/protobuf/e;

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Landroidx/datastore/preferences/protobuf/i;->a:Ljava/lang/Class;

    if-eqz v3, :cond_1

    invoke-virtual {v3, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Message classes must extend GeneratedMessage or GeneratedMessageLite"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    iget-object v1, v1, LxZ1;->b:Ljava/lang/Object;

    check-cast v1, LvV0;

    invoke-virtual {v1, p1}, LvV0;->a(Ljava/lang/Class;)Lky1;

    move-result-object v3

    iget v1, v3, Lky1;->d:I

    iget-object v4, v3, Lky1;->a:Landroidx/datastore/preferences/protobuf/a;

    const/4 v5, 0x2

    and-int/2addr v1, v5

    const-string v6, "Protobuf runtime is not correctly loaded."

    if-ne v1, v5, :cond_4

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Landroidx/datastore/preferences/protobuf/i;->c:Landroidx/datastore/preferences/protobuf/l;

    sget-object v2, Le50;->a:Lb50;

    new-instance v3, Landroidx/datastore/preferences/protobuf/h;

    invoke-direct {v3, v1, v2, v4}, Landroidx/datastore/preferences/protobuf/h;-><init>(Landroidx/datastore/preferences/protobuf/j;Lb50;Landroidx/datastore/preferences/protobuf/a;)V

    goto/16 :goto_2

    :cond_2
    sget-object v1, Landroidx/datastore/preferences/protobuf/i;->b:Landroidx/datastore/preferences/protobuf/j;

    sget-object v2, Le50;->b:Lb50;

    if-eqz v2, :cond_3

    new-instance v3, Landroidx/datastore/preferences/protobuf/h;

    invoke-direct {v3, v1, v2, v4}, Landroidx/datastore/preferences/protobuf/h;-><init>(Landroidx/datastore/preferences/protobuf/j;Lb50;Landroidx/datastore/preferences/protobuf/a;)V

    goto :goto_2

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v6}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_7

    move-object v1, v4

    sget-object v4, LI81;->b:LF81;

    sget-object v5, LhP0;->b:LgP0;

    sget-object v6, Landroidx/datastore/preferences/protobuf/i;->c:Landroidx/datastore/preferences/protobuf/l;

    invoke-virtual {v3}, Lky1;->a()I

    move-result v7

    invoke-static {v7}, LLz;->A(I)I

    move-result v7

    if-eq v7, v2, :cond_5

    sget-object v1, Le50;->a:Lb50;

    :cond_5
    move-object v7, v1

    sget-object v8, LXV0;->b:LUV0;

    sget-object v1, Landroidx/datastore/preferences/protobuf/g;->n:[I

    instance-of v1, v3, Lky1;

    if-eqz v1, :cond_6

    invoke-static/range {v3 .. v8}, Landroidx/datastore/preferences/protobuf/g;->w(Lky1;LF81;LgP0;Landroidx/datastore/preferences/protobuf/j;Lb50;LUV0;)Landroidx/datastore/preferences/protobuf/g;

    move-result-object v3

    goto :goto_2

    :cond_6
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_7
    move-object v1, v4

    sget-object v4, LI81;->a:LF81;

    sget-object v5, LhP0;->a:LgP0;

    move-object v7, v6

    sget-object v6, Landroidx/datastore/preferences/protobuf/i;->b:Landroidx/datastore/preferences/protobuf/j;

    invoke-virtual {v3}, Lky1;->a()I

    move-result v8

    invoke-static {v8}, LLz;->A(I)I

    move-result v8

    if-eq v8, v2, :cond_8

    sget-object v1, Le50;->b:Lb50;

    if-eqz v1, :cond_9

    :cond_8
    move-object v7, v1

    goto :goto_1

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v7}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_1
    sget-object v8, LXV0;->a:LUV0;

    sget-object v1, Landroidx/datastore/preferences/protobuf/g;->n:[I

    instance-of v1, v3, Lky1;

    if-eqz v1, :cond_b

    invoke-static/range {v3 .. v8}, Landroidx/datastore/preferences/protobuf/g;->w(Lky1;LF81;LgP0;Landroidx/datastore/preferences/protobuf/j;Lb50;LUV0;)Landroidx/datastore/preferences/protobuf/g;

    move-result-object v3

    :goto_2
    invoke-virtual {v0, p1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LpM1;

    if-eqz p1, :cond_a

    return-object p1

    :cond_a
    return-object v3

    :cond_b
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/ClassCastException;

    invoke-direct {p1}, Ljava/lang/ClassCastException;-><init>()V

    throw p1

    :cond_c
    return-object v1
.end method
