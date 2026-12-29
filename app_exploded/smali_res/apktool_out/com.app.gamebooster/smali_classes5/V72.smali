.class public final synthetic LV72;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:LeN0;

.field public final synthetic b:Lq82;

.field public final synthetic c:LB82;

.field public final synthetic d:Z

.field public final synthetic e:Z

.field public final synthetic f:Lvd1;

.field public final synthetic g:LNi2;

.field public final synthetic h:Lkotlin/jvm/functions/Function1;

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(LeN0;Lq82;LB82;ZZLvd1;LNi2;Lkotlin/jvm/functions/Function1;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LV72;->a:LeN0;

    iput-object p2, p0, LV72;->b:Lq82;

    iput-object p3, p0, LV72;->c:LB82;

    iput-boolean p4, p0, LV72;->d:Z

    iput-boolean p5, p0, LV72;->e:Z

    iput-object p6, p0, LV72;->f:Lvd1;

    iput-object p7, p0, LV72;->g:LNi2;

    iput-object p8, p0, LV72;->h:Lkotlin/jvm/functions/Function1;

    iput p9, p0, LV72;->i:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Lh11;

    move-object/from16 v1, p2

    check-cast v1, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v1, LfC;

    const v2, 0x32c59664

    invoke-virtual {v1, v2}, LfC;->Y(I)V

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LWB;->a:LZ81;

    if-ne v2, v3, :cond_0

    new-instance v2, Lq92;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_0
    move-object v10, v2

    check-cast v10, Lq92;

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_1

    new-instance v2, LZL;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    move-object v13, v2

    check-cast v13, LZL;

    new-instance v16, LU72;

    iget-object v5, v0, LV72;->a:LeN0;

    iget-object v6, v0, LV72;->b:Lq82;

    iget-object v7, v0, LV72;->c:LB82;

    iget-boolean v8, v0, LV72;->d:Z

    iget-boolean v9, v0, LV72;->e:Z

    iget-object v11, v0, LV72;->f:Lvd1;

    iget-object v12, v0, LV72;->g:LNi2;

    iget-object v14, v0, LV72;->h:Lkotlin/jvm/functions/Function1;

    iget v15, v0, LV72;->i:I

    move-object/from16 v4, v16

    invoke-direct/range {v4 .. v15}, LU72;-><init>(LeN0;Lq82;LB82;ZZLq92;Lvd1;LNi2;LZL;Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v1, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_2

    if-ne v5, v3, :cond_3

    :cond_2
    new-instance v14, LV;

    const/16 v20, 0x0

    const/16 v21, 0x10

    const/4 v15, 0x1

    const-class v17, LU72;

    const-string v18, "process"

    const-string v19, "process-ZmokQxo(Landroid/view/KeyEvent;)Z"

    move-object/from16 v16, v4

    invoke-direct/range {v14 .. v21}, LV;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v14}, LfC;->j0(Ljava/lang/Object;)V

    move-object v5, v14

    :cond_3
    check-cast v5, LtE0;

    check-cast v5, Lkotlin/jvm/functions/Function1;

    invoke-static {v5}, LYI;->C(Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, LfC;->p(Z)V

    return-object v2
.end method
