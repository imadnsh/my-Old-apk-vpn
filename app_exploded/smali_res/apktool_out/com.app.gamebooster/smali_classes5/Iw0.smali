.class public final LIw0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LfN0;

.field public final b:Lma;

.field public final c:Ljava/lang/Object;

.field public final d:LX31;

.field public e:Z


# direct methods
.method public constructor <init>(LfN0;Lma;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIw0;->a:LfN0;

    iput-object p2, p0, LIw0;->b:Lma;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIw0;->c:Ljava/lang/Object;

    new-instance p1, LX31;

    const/16 p2, 0x10

    new-array p2, p2, [Ljr2;

    invoke-direct {p1, p2}, LX31;-><init>([Ljava/lang/Object;)V

    iput-object p1, p0, LIw0;->d:LX31;

    return-void
.end method
