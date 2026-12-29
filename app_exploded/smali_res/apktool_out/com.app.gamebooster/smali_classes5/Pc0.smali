.class public final LPc0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public a:Z

.field public b:I

.field public c:I

.field public final synthetic d:LQc0;


# direct methods
.method public constructor <init>(LQc0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPc0;->d:LQc0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, LPc0;->d:LQc0;

    iget-object v9, v1, LQc0;->b:LNc0;

    iget-boolean v2, v0, LPc0;->a:Z

    if-eqz v2, :cond_0

    return-void

    :cond_0
    iget v2, v0, LPc0;->b:I

    invoke-virtual {v9}, LNc0;->a()I

    move-result v3

    iget-object v4, v1, LQc0;->b:LNc0;

    iget v5, v4, LNc0;->f:I

    add-int/lit8 v5, v5, -0x1

    sub-int/2addr v3, v5

    add-int v6, v3, v2

    iput v6, v0, LPc0;->b:I

    iget v2, v0, LPc0;->c:I

    iget v3, v4, LNc0;->h:I

    add-int v7, v2, v3

    iput v7, v0, LPc0;->c:I

    iget-wide v2, v4, LNc0;->e:J

    iget-wide v10, v4, LNc0;->d:J

    cmp-long v8, v2, v10

    if-nez v8, :cond_1

    const-wide/16 v12, 0x0

    const-wide v16, 0x41cdcd6500000000L    # 1.0E9

    goto :goto_0

    :cond_1
    const-wide v16, 0x41cdcd6500000000L    # 1.0E9

    int-to-double v12, v5

    mul-double v12, v12, v16

    sub-long v14, v2, v10

    long-to-double v14, v14

    div-double/2addr v12, v14

    :goto_0
    if-nez v8, :cond_2

    const-wide/16 v14, 0x0

    goto :goto_1

    :cond_2
    iget v5, v4, LNc0;->i:I

    add-int/lit8 v5, v5, -0x1

    int-to-double v14, v5

    mul-double v14, v14, v16

    sub-long/2addr v2, v10

    long-to-double v2, v2

    div-double/2addr v14, v2

    :goto_1
    iget-boolean v8, v4, LNc0;->k:Z

    move-wide v2, v12

    move-wide v4, v14

    invoke-virtual/range {v1 .. v8}, LQc0;->a(DDIIZ)V

    const-wide/16 v2, -0x1

    iput-wide v2, v9, LNc0;->d:J

    iput-wide v2, v9, LNc0;->e:J

    const/4 v2, 0x0

    iput v2, v9, LNc0;->f:I

    iput v2, v9, LNc0;->h:I

    iput v2, v9, LNc0;->i:I

    const-wide/16 v2, 0x1f4

    invoke-virtual {v1, v0, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
