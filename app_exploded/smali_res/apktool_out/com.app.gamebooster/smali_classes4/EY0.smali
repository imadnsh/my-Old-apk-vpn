.class public final LEY0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyY0;


# instance fields
.field public final a:LnW0;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/util/ArrayList;

.field public d:I

.field public e:Z


# direct methods
.method public constructor <init>(LtY0;Z)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LnW0;

    invoke-direct {v0, p1, p2}, LnW0;-><init>(LtY0;Z)V

    iput-object v0, p0, LEY0;->a:LnW0;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LEY0;->c:Ljava/util/ArrayList;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LEY0;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final getTimeline()Landroidx/media3/common/Timeline;
    .locals 1

    iget-object v0, p0, LEY0;->a:LnW0;

    iget-object v0, v0, LnW0;->o:LlW0;

    return-object v0
.end method

.method public final getUid()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LEY0;->b:Ljava/lang/Object;

    return-object v0
.end method
