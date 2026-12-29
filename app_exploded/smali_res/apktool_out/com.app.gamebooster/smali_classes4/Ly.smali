.class public final LLy;
.super LLQ;
.source "SourceFile"

# interfaces
.implements LXp1;
.implements LNC;
.implements LTI0;


# instance fields
.field public c:LF7;

.field public d:Z

.field public e:I

.field public f:F

.field public g:F

.field public h:J

.field public final i:LZ32;

.field public final j:LZ32;


# direct methods
.method public constructor <init>(LF7;ZI)V
    .locals 1

    invoke-direct {p0}, LLQ;-><init>()V

    iput-object p1, p0, LLy;->c:LF7;

    iput-boolean p2, p0, LLy;->d:Z

    iput p3, p0, LLy;->e:I

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LLy;->h:J

    new-instance p1, LJy;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, LJy;-><init>(LLy;LyF;)V

    sget-object p3, LS32;->a:LLp1;

    new-instance p3, LZ32;

    sget-object v0, LT32;->a:LT32;

    invoke-direct {p3, p2, p2, v0}, LZ32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V

    iput-object p1, p3, LZ32;->c:LP32;

    invoke-virtual {p0, p3}, LLQ;->r0(LJQ;)V

    iput-object p3, p0, LLy;->i:LZ32;

    new-instance p1, LGy;

    invoke-direct {p1, p0, p2}, LGy;-><init>(LLy;LyF;)V

    new-instance p3, LZ32;

    invoke-direct {p3, p2, p2, v0}, LZ32;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)V

    iput-object p1, p3, LZ32;->c:LP32;

    invoke-virtual {p0, p3}, LLQ;->r0(LJQ;)V

    iput-object p3, p0, LLy;->j:LZ32;

    return-void
.end method


# virtual methods
.method public final V()V
    .locals 1

    iget-object v0, p0, LLy;->i:LZ32;

    invoke-virtual {v0}, LZ32;->V()V

    iget-object v0, p0, LLy;->j:LZ32;

    invoke-virtual {v0}, LZ32;->V()V

    return-void
.end method

.method public final f(J)V
    .locals 0

    invoke-static {p1, p2}, LH02;->x(J)J

    move-result-wide p1

    iput-wide p1, p0, LLy;->h:J

    return-void
.end method

.method public final m(LLp1;LNp1;J)V
    .locals 1

    iget-object v0, p0, LLy;->i:LZ32;

    invoke-virtual {v0, p1, p2, p3, p4}, LZ32;->m(LLp1;LNp1;J)V

    iget-object v0, p0, LLy;->j:LZ32;

    invoke-virtual {v0, p1, p2, p3, p4}, LZ32;->m(LLp1;LNp1;J)V

    return-void
.end method
