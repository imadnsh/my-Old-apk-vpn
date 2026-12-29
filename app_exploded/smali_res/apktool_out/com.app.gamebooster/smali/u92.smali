.class public final enum Lu92;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum b:Lu92;

.field public static final c:Ljava/util/HashMap;

.field public static final synthetic d:[Lu92;


# instance fields
.field public final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v0, Lu92;

    const-string v1, "none"

    const-string v2, "None"

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3, v1}, Lu92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Lu92;->b:Lu92;

    new-instance v1, Lu92;

    const/4 v2, 0x1

    const-string v4, "underline"

    const-string v5, "Underline"

    invoke-direct {v1, v5, v2, v4}, Lu92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v2, Lu92;

    const/4 v4, 0x2

    const-string v5, "overline"

    const-string v6, "Overline"

    invoke-direct {v2, v6, v4, v5}, Lu92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v4, Lu92;

    const/4 v5, 0x3

    const-string v6, "line-through"

    const-string v7, "LineThrough"

    invoke-direct {v4, v7, v5, v6}, Lu92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v5, Lu92;

    const/4 v6, 0x4

    const-string v7, "blink"

    const-string v8, "Blink"

    invoke-direct {v5, v8, v6, v7}, Lu92;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    filled-new-array {v0, v1, v2, v4, v5}, [Lu92;

    move-result-object v0

    sput-object v0, Lu92;->d:[Lu92;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lu92;->c:Ljava/util/HashMap;

    invoke-static {}, Lu92;->values()[Lu92;

    move-result-object v0

    array-length v1, v0

    :goto_0
    if-ge v3, v1, :cond_0

    aget-object v2, v0, v3

    sget-object v4, Lu92;->c:Ljava/util/HashMap;

    iget-object v5, v2, Lu92;->a:Ljava/lang/String;

    invoke-virtual {v4, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Lu92;->a:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lu92;
    .locals 1

    const-class v0, Lu92;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lu92;

    return-object p0
.end method

.method public static values()[Lu92;
    .locals 1

    sget-object v0, Lu92;->d:[Lu92;

    invoke-virtual {v0}, [Lu92;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lu92;

    return-object v0
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lu92;->a:Ljava/lang/String;

    return-object v0
.end method
