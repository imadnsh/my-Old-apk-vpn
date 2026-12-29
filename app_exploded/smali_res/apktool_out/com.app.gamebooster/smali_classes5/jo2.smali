.class public final Ljo2;
.super Llo2;
.source "SourceFile"


# instance fields
.field public final i:D


# direct methods
.method public constructor <init>(LwB1;Ljava/lang/reflect/Method;D)V
    .locals 1

    .line 1
    const-string v0, "number"

    invoke-direct {p0, p1, v0, p2}, Llo2;-><init>(LwB1;Ljava/lang/String;Ljava/lang/reflect/Method;)V

    .line 2
    iput-wide p3, p0, Ljo2;->i:D

    return-void
.end method

.method public constructor <init>(LxB1;Ljava/lang/reflect/Method;ID)V
    .locals 1

    .line 3
    const-string v0, "number"

    invoke-direct {p0, p1, v0, p2, p3}, Llo2;-><init>(LxB1;Ljava/lang/String;Ljava/lang/reflect/Method;I)V

    .line 4
    iput-wide p4, p0, Ljo2;->i:D

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    if-nez p2, :cond_0

    iget-wide p1, p0, Ljo2;->i:D

    goto :goto_0

    :cond_0
    check-cast p2, Ljava/lang/Double;

    invoke-virtual {p2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p1

    :goto_0
    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    return-object p1
.end method
