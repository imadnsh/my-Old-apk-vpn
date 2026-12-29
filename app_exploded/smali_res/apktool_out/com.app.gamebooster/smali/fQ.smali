.class public final LfQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public final a:Z

.field public final b:Z


# direct methods
.method public constructor <init>(Landroidx/media3/common/Format;I)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget p1, p1, Landroidx/media3/common/Format;->selectionFlags:I

    const/4 v0, 0x1

    and-int/2addr p1, v0

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iput-boolean v0, p0, LfQ;->a:Z

    invoke-static {p2, v1}, LUG1;->a(IZ)Z

    move-result p1

    iput-boolean p1, p0, LfQ;->b:Z

    return-void
.end method


# virtual methods
.method public final compareTo(Ljava/lang/Object;)I
    .locals 3

    check-cast p1, LfQ;

    iget-boolean v0, p0, LfQ;->b:Z

    iget-boolean v1, p1, LfQ;->b:Z

    sget-object v2, LMA;->a:LKA;

    invoke-virtual {v2, v0, v1}, LKA;->c(ZZ)LMA;

    move-result-object v0

    iget-boolean v1, p0, LfQ;->a:Z

    iget-boolean p1, p1, LfQ;->a:Z

    invoke-virtual {v0, v1, p1}, LMA;->c(ZZ)LMA;

    move-result-object p1

    invoke-virtual {p1}, LMA;->e()I

    move-result p1

    return p1
.end method
