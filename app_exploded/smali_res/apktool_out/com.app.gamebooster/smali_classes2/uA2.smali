.class public final LuA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcz2;


# instance fields
.field public A:J

.field public B:J

.field public C:J

.field public D:J

.field public E:I

.field public F:I

.field public a:I

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:I

.field public volatile m:Z

.field public volatile n:I

.field public volatile o:I

.field public volatile p:I

.field public volatile q:I

.field public volatile r:I

.field public s:I

.field public t:J

.field public u:J

.field public v:J

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:J


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LuA2;->m:Z

    const v1, 0x7fffffff

    iput v1, p0, LuA2;->n:I

    iput v1, p0, LuA2;->o:I

    iput v1, p0, LuA2;->p:I

    iput v1, p0, LuA2;->q:I

    iput v1, p0, LuA2;->r:I

    iput v0, p0, LuA2;->s:I

    const-wide/16 v1, -0x1

    iput-wide v1, p0, LuA2;->t:J

    iput-wide v1, p0, LuA2;->u:J

    iput-wide v1, p0, LuA2;->v:J

    iput-boolean v0, p0, LuA2;->w:Z

    iput-boolean v0, p0, LuA2;->x:Z

    iput-boolean v0, p0, LuA2;->y:Z

    const-wide/32 v1, 0x7fffffff

    iput-wide v1, p0, LuA2;->z:J

    iput-wide v1, p0, LuA2;->A:J

    iput-wide v1, p0, LuA2;->B:J

    iput-wide v1, p0, LuA2;->C:J

    iput-wide v1, p0, LuA2;->D:J

    iput v0, p0, LuA2;->E:I

    iput v0, p0, LuA2;->F:I

    return-void
.end method


# virtual methods
.method public final a()Z
    .locals 2

    iget v0, p0, LuA2;->a:I

    iget v1, p0, LuA2;->b:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->c:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->d:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->f:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->e:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->g:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->h:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->i:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->j:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->k:I

    add-int/2addr v0, v1

    iget v1, p0, LuA2;->l:I

    add-int/2addr v0, v1

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method
