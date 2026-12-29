.class public final LXu1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final c:LXu1;


# instance fields
.field public final a:LK71;

.field public final b:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LXu1;

    invoke-direct {v0}, LXu1;-><init>()V

    sput-object v0, LXu1;->c:LXu1;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, LXu1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v0, LK71;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LK71;-><init>(I)V

    iput-object v0, p0, LXu1;->a:LK71;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Class;)LnM1;
    .locals 9

    const-string v0, "messageType"

    invoke-static {p1, v0}, Lmy0;->a(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LXu1;->b:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LnM1;

    if-nez v1, :cond_a

    iget-object v1, p0, LXu1;->a:LK71;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Landroidx/glance/appwidget/protobuf/i;->a:Ljava/lang/Class;

    const-class v2, Landroidx/glance/appwidget/protobuf/e;

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-nez v3, :cond_1

    sget-object v3, Landroidx/glance/appwidget/protobuf/i;->a:Ljava/lang/Class;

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
    iget-object v1, v1, LK71;->b:Ljava/lang/Object;

    check-cast v1, LtV0;

    invoke-virtual {v1, p1}, LtV0;->a(Ljava/lang/Class;)Liy1;

    move-result-object v3

    iget v1, v3, Liy1;->d:I

    iget-object v4, v3, Liy1;->a:Landroidx/glance/appwidget/protobuf/a;

    const/4 v5, 0x2

    and-int/2addr v1, v5

    const-string v6, "Protobuf runtime is not correctly loaded."

    if-ne v1, v5, :cond_4

    invoke-virtual {v2, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Landroidx/glance/appwidget/protobuf/i;->d:Landroidx/glance/appwidget/protobuf/l;

    sget-object v2, Lc50;->a:LZ40;

    new-instance v3, Landroidx/glance/appwidget/protobuf/h;

    invoke-direct {v3, v1, v2, v4}, Landroidx/glance/appwidget/protobuf/h;-><init>(Landroidx/glance/appwidget/protobuf/j;LZ40;Landroidx/glance/appwidget/protobuf/a;)V

    goto :goto_1

    :cond_2
    sget-object v1, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/j;

    sget-object v2, Lc50;->b:LZ40;

    if-eqz v2, :cond_3

    new-instance v3, Landroidx/glance/appwidget/protobuf/h;

    invoke-direct {v3, v1, v2, v4}, Landroidx/glance/appwidget/protobuf/h;-><init>(Landroidx/glance/appwidget/protobuf/j;LZ40;Landroidx/glance/appwidget/protobuf/a;)V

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

    iget v1, v3, Liy1;->d:I

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_5

    sget-object v4, LG81;->b:LD81;

    sget-object v5, LfP0;->b:LdP0;

    sget-object v6, Landroidx/glance/appwidget/protobuf/i;->d:Landroidx/glance/appwidget/protobuf/l;

    sget-object v7, Lc50;->a:LZ40;

    sget-object v8, LVV0;->b:LSV0;

    invoke-static/range {v3 .. v8}, Landroidx/glance/appwidget/protobuf/g;->z(Liy1;LD81;LfP0;Landroidx/glance/appwidget/protobuf/j;LZ40;LSV0;)Landroidx/glance/appwidget/protobuf/g;

    move-result-object v3

    goto :goto_1

    :cond_5
    sget-object v4, LG81;->b:LD81;

    sget-object v5, LfP0;->b:LdP0;

    sget-object v6, Landroidx/glance/appwidget/protobuf/i;->d:Landroidx/glance/appwidget/protobuf/l;

    const/4 v7, 0x0

    sget-object v8, LVV0;->b:LSV0;

    invoke-static/range {v3 .. v8}, Landroidx/glance/appwidget/protobuf/g;->z(Liy1;LD81;LfP0;Landroidx/glance/appwidget/protobuf/j;LZ40;LSV0;)Landroidx/glance/appwidget/protobuf/g;

    move-result-object v3

    goto :goto_1

    :cond_6
    iget v1, v3, Liy1;->d:I

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_8

    sget-object v4, LG81;->a:LD81;

    sget-object v5, LfP0;->a:LbP0;

    move-object v1, v6

    sget-object v6, Landroidx/glance/appwidget/protobuf/i;->b:Landroidx/glance/appwidget/protobuf/j;

    sget-object v7, Lc50;->b:LZ40;

    if-eqz v7, :cond_7

    sget-object v8, LVV0;->a:LSV0;

    invoke-static/range {v3 .. v8}, Landroidx/glance/appwidget/protobuf/g;->z(Liy1;LD81;LfP0;Landroidx/glance/appwidget/protobuf/j;LZ40;LSV0;)Landroidx/glance/appwidget/protobuf/g;

    move-result-object v3

    goto :goto_1

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_8
    sget-object v4, LG81;->a:LD81;

    sget-object v5, LfP0;->a:LbP0;

    sget-object v6, Landroidx/glance/appwidget/protobuf/i;->c:Landroidx/glance/appwidget/protobuf/j;

    const/4 v7, 0x0

    sget-object v8, LVV0;->a:LSV0;

    invoke-static/range {v3 .. v8}, Landroidx/glance/appwidget/protobuf/g;->z(Liy1;LD81;LfP0;Landroidx/glance/appwidget/protobuf/j;LZ40;LSV0;)Landroidx/glance/appwidget/protobuf/g;

    move-result-object v3

    :goto_1
    invoke-virtual {v0, p1, v3}, Ljava/util/concurrent/ConcurrentHashMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LnM1;

    if-eqz p1, :cond_9

    return-object p1

    :cond_9
    return-object v3

    :cond_a
    return-object v1
.end method
