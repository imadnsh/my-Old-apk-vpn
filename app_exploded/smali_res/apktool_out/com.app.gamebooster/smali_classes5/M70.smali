.class public final enum LM70;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:LM70;

.field public static final c:Ljava/util/HashMap;

.field public static final synthetic d:[LM70;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, LM70;

    const-string v1, "unknown"

    const-string v2, "UNKNOWN"

    const/4 v6, 0x0

    invoke-direct {v0, v2, v6, v1}, LM70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v1, LM70;

    const/4 v2, 0x1

    const-string v3, "normal"

    const-string v4, "NORMAL"

    invoke-direct {v1, v4, v2, v3}, LM70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v2, LM70;

    const/4 v3, 0x2

    const-string v4, "multiply"

    const-string v5, "MULTIPLY"

    invoke-direct {v2, v5, v3, v4}, LM70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v2, LM70;->b:LM70;

    new-instance v3, LM70;

    const/4 v4, 0x3

    const-string v5, "screen"

    const-string v7, "SCREEN"

    invoke-direct {v3, v7, v4, v5}, LM70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v4, LM70;

    const/4 v5, 0x4

    const-string v7, "darken"

    const-string v8, "DARKEN"

    invoke-direct {v4, v8, v5, v7}, LM70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v5, LM70;

    const/4 v7, 0x5

    const-string v8, "lighten"

    const-string v9, "LIGHTEN"

    invoke-direct {v5, v9, v7, v8}, LM70;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    filled-new-array/range {v0 .. v5}, [LM70;

    move-result-object v0

    sput-object v0, LM70;->d:[LM70;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LM70;->c:Ljava/util/HashMap;

    invoke-static {}, LM70;->values()[LM70;

    move-result-object v0

    array-length v1, v0

    :goto_0
    if-ge v6, v1, :cond_0

    aget-object v2, v0, v6

    sget-object v3, LM70;->c:Ljava/util/HashMap;

    iget-object v4, v2, LM70;->a:Ljava/lang/String;

    invoke-virtual {v3, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LM70;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LM70;
    .locals 1

    const-class v0, LM70;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LM70;

    return-object p0
.end method

.method public static values()[LM70;
    .locals 1

    sget-object v0, LM70;->d:[LM70;

    invoke-virtual {v0}, [LM70;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LM70;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LM70;->a:Ljava/lang/String;

    return-object v0
.end method
