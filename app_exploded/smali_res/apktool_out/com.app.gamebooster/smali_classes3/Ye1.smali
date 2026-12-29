.class public final LYe1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lgn0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LYe1$b;
    }
.end annotation


# instance fields
.field public final a:Lkn0;

.field public final b:Lte0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LYe1$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LYe1$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lkn0;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkn0;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "logger"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isDiagnosticsEnabled"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LYe1;->a:Lkn0;

    .line 3
    iput-object p2, p0, LYe1;->b:Lte0;

    return-void
.end method

.method public synthetic constructor <init>(Lkn0;Lte0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    .line 4
    sget-object p2, LYe1$a;->i:LYe1$a;

    .line 5
    :cond_0
    invoke-direct {p0, p1, p2}, LYe1;-><init>(Lkn0;Lte0;)V

    return-void
.end method
