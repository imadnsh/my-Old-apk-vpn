.class public final enum LXr1;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final e:Ljava/util/Set;

.field public static final enum f:LXr1;

.field public static final enum g:LXr1;

.field public static final enum h:LXr1;

.field public static final enum i:LXr1;

.field public static final enum j:LXr1;

.field public static final enum k:LXr1;

.field public static final enum l:LXr1;

.field public static final enum m:LXr1;

.field public static final synthetic n:[LXr1;


# instance fields
.field public final a:Lo41;

.field public final b:Lo41;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, LXr1;

    const/4 v1, 0x0

    const-string v2, "Boolean"

    const-string v3, "BOOLEAN"

    invoke-direct {v0, v3, v1, v2}, LXr1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, LXr1;->f:LXr1;

    new-instance v1, LXr1;

    const/4 v2, 0x1

    const-string v3, "Char"

    const-string v4, "CHAR"

    invoke-direct {v1, v4, v2, v3}, LXr1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v1, LXr1;->g:LXr1;

    new-instance v2, LXr1;

    const/4 v3, 0x2

    const-string v4, "Byte"

    const-string v5, "BYTE"

    invoke-direct {v2, v5, v3, v4}, LXr1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LXr1;->h:LXr1;

    new-instance v3, LXr1;

    const/4 v4, 0x3

    const-string v5, "Short"

    const-string v6, "SHORT"

    invoke-direct {v3, v6, v4, v5}, LXr1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v3, LXr1;->i:LXr1;

    new-instance v4, LXr1;

    const/4 v5, 0x4

    const-string v6, "Int"

    const-string v7, "INT"

    invoke-direct {v4, v7, v5, v6}, LXr1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v4, LXr1;->j:LXr1;

    new-instance v5, LXr1;

    const/4 v6, 0x5

    const-string v7, "Float"

    const-string v8, "FLOAT"

    invoke-direct {v5, v8, v6, v7}, LXr1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v5, LXr1;->k:LXr1;

    new-instance v6, LXr1;

    const/4 v7, 0x6

    const-string v8, "Long"

    const-string v9, "LONG"

    invoke-direct {v6, v9, v7, v8}, LXr1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v6, LXr1;->l:LXr1;

    new-instance v7, LXr1;

    const/4 v8, 0x7

    const-string v9, "Double"

    const-string v10, "DOUBLE"

    invoke-direct {v7, v10, v8, v9}, LXr1;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v7, LXr1;->m:LXr1;

    filled-new-array/range {v0 .. v7}, [LXr1;

    move-result-object v0

    sput-object v0, LXr1;->n:[LXr1;

    invoke-static {v0}, LLV1;->s([Ljava/lang/Enum;)Lv10;

    move-object v8, v5

    move-object v9, v6

    move-object v10, v7

    move-object v5, v2

    move-object v6, v3

    move-object v7, v4

    move-object v4, v1

    filled-new-array/range {v4 .. v10}, [LXr1;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, LXr1;->e:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    invoke-static {p3}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p1

    iput-object p1, p0, LXr1;->a:Lo41;

    const-string p1, "Array"

    invoke-virtual {p3, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p1

    iput-object p1, p0, LXr1;->b:Lo41;

    sget-object p1, LOM0;->b:LOM0;

    new-instance p2, LWr1;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, LWr1;-><init>(LXr1;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, LXr1;->c:Ljava/lang/Object;

    new-instance p2, LWr1;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, LWr1;-><init>(LXr1;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LXr1;->d:Ljava/lang/Object;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LXr1;
    .locals 1

    const-class v0, LXr1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LXr1;

    return-object p0
.end method

.method public static values()[LXr1;
    .locals 1

    sget-object v0, LXr1;->n:[LXr1;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LXr1;

    return-object v0
.end method
