.class public final LGG1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LfS0;

.field public final b:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x3

    const/4 v2, 0x0

    .line 1
    invoke-direct {p0, v2, v0, v1, v2}, LGG1;-><init>(LfS0;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(LfS0;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LGG1;->a:LfS0;

    .line 4
    iput-boolean p2, p0, LGG1;->b:Z

    return-void
.end method

.method public synthetic constructor <init>(LfS0;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_2

    if-eqz p1, :cond_1

    .line 5
    sget-object p2, LfS0;->NONE:LfS0;

    if-eq p1, p2, :cond_1

    const/4 p2, 0x1

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    .line 6
    :cond_2
    :goto_0
    invoke-direct {p0, p1, p2}, LGG1;-><init>(LfS0;Z)V

    return-void
.end method
