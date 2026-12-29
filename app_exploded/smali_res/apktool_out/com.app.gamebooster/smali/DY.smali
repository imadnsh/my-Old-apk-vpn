.class public final LDY;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lom0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LDY$a;
    }
.end annotation


# instance fields
.field public final a:Lsu0;

.field public final b:Lbp0;

.field public final c:LF20;

.field public final d:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LDY$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LDY$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lsu0;Lbp0;Lkp0;)V
    .locals 1

    const-string v0, "_state"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_session"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_time"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LDY;->a:Lsu0;

    iput-object p2, p0, LDY;->b:Lbp0;

    new-instance p1, LF20;

    invoke-direct {p1}, LF20;-><init>()V

    iput-object p1, p0, LDY;->c:LF20;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LDY;->d:Ljava/util/ArrayList;

    return-void
.end method

.method public static a(DD)Z
    .locals 0

    sub-double/2addr p0, p2

    invoke-static {p0, p1}, Ljava/lang/Math;->abs(D)D

    move-result-wide p0

    const-wide p2, 0x3fd3333333333333L    # 0.3

    cmpg-double p0, p0, p2

    if-gez p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method
