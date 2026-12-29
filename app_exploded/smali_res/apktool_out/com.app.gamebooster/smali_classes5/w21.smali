.class public final Lw21;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LPc2;

.field public final b:Lad2;

.field public final c:LYc2;

.field public final d:LWe2;

.field public e:I


# direct methods
.method public constructor <init>(LPc2;Lad2;LYc2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lw21;->a:LPc2;

    iput-object p2, p0, Lw21;->b:Lad2;

    iput-object p3, p0, Lw21;->c:LYc2;

    iget-object p1, p1, LPc2;->f:Landroidx/media3/common/Format;

    iget-object p1, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string p2, "audio/true-hd"

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    new-instance p1, LWe2;

    invoke-direct {p1}, LWe2;-><init>()V

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Lw21;->d:LWe2;

    return-void
.end method
