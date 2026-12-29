.class public final LPy0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:LxL0;


# direct methods
.method public constructor <init>(IILxL0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LPy0;->a:I

    iput p2, p0, LPy0;->b:I

    iput-object p3, p0, LPy0;->c:LxL0;

    if-ltz p1, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, "startIndex should be >= 0"

    invoke-static {p1}, Lvw0;->a(Ljava/lang/String;)V

    :goto_0
    if-lez p2, :cond_1

    return-void

    :cond_1
    const-string p1, "size should be > 0"

    invoke-static {p1}, Lvw0;->a(Ljava/lang/String;)V

    return-void
.end method
