.class public final synthetic Lni1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:Ljj1;

.field public final synthetic b:Ljava/util/ArrayList;

.field public final synthetic c:Z

.field public final synthetic d:I

.field public final synthetic e:F

.field public final synthetic f:LXi1;

.field public final synthetic g:Lte0;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:Lte0;


# direct methods
.method public synthetic constructor <init>(Ljj1;Ljava/util/ArrayList;ZIFLXi1;Lte0;Lkotlin/jvm/functions/Function2;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lni1;->a:Ljj1;

    iput-object p2, p0, Lni1;->b:Ljava/util/ArrayList;

    iput-boolean p3, p0, Lni1;->c:Z

    iput p4, p0, Lni1;->d:I

    iput p5, p0, Lni1;->e:F

    iput-object p6, p0, Lni1;->f:LXi1;

    iput-object p7, p0, Lni1;->g:Lte0;

    iput-object p8, p0, Lni1;->h:Lkotlin/jvm/functions/Function2;

    iput-object p9, p0, Lni1;->i:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LQc;

    move-object/from16 v14, p2

    check-cast v14, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "$this$AnimatedVisibility"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v0, Lni1;->f:LXi1;

    iget-object v9, v1, LXi1;->l:Ljava/lang/String;

    iget v10, v1, LXi1;->g:F

    const/16 v15, 0xc00

    const/16 v16, 0x1

    const/4 v2, 0x0

    iget-object v3, v0, Lni1;->a:Ljj1;

    iget-object v4, v0, Lni1;->b:Ljava/util/ArrayList;

    const/4 v5, 0x1

    iget-boolean v6, v0, Lni1;->c:Z

    iget v7, v0, Lni1;->d:I

    iget v8, v0, Lni1;->e:F

    iget-object v11, v0, Lni1;->g:Lte0;

    iget-object v12, v0, Lni1;->h:Lkotlin/jvm/functions/Function2;

    iget-object v13, v0, Lni1;->i:Lte0;

    invoke-static/range {v2 .. v16}, LFB1;->I(Lh11;Ljj1;Ljava/util/ArrayList;ZZIFLjava/lang/String;FLte0;Lkotlin/jvm/functions/Function2;Lte0;LXB;II)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
