.class public final synthetic Lmi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Ljj1;

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:Z

.field public final synthetic e:I

.field public final synthetic f:F

.field public final synthetic g:LXi1;

.field public final synthetic h:Lte0;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Lte0;


# direct methods
.method public synthetic constructor <init>(FLjj1;Ljava/util/ArrayList;ZIFLXi1;Lte0;Lkotlin/jvm/functions/Function2;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lmi1;->a:F

    iput-object p2, p0, Lmi1;->b:Ljj1;

    iput-object p3, p0, Lmi1;->c:Ljava/util/ArrayList;

    iput-boolean p4, p0, Lmi1;->d:Z

    iput p5, p0, Lmi1;->e:I

    iput p6, p0, Lmi1;->f:F

    iput-object p7, p0, Lmi1;->g:LXi1;

    iput-object p8, p0, Lmi1;->h:Lte0;

    iput-object p9, p0, Lmi1;->i:Lkotlin/jvm/functions/Function2;

    iput-object p10, p0, Lmi1;->j:Lte0;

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

    sget-object v1, Le11;->a:Le11;

    const/high16 v2, 0x7fc00000    # Float.NaN

    iget v3, v0, Lmi1;->a:F

    invoke-static {v1, v2, v3}, Landroidx/compose/foundation/layout/b;->q(Lh11;FF)Lh11;

    move-result-object v2

    iget-object v1, v0, Lmi1;->g:LXi1;

    iget-object v9, v1, LXi1;->l:Ljava/lang/String;

    iget v10, v1, LXi1;->g:F

    const/16 v15, 0xc00

    const/16 v16, 0x0

    iget-object v3, v0, Lmi1;->b:Ljj1;

    iget-object v4, v0, Lmi1;->c:Ljava/util/ArrayList;

    const/4 v5, 0x0

    iget-boolean v6, v0, Lmi1;->d:Z

    iget v7, v0, Lmi1;->e:I

    iget v8, v0, Lmi1;->f:F

    iget-object v11, v0, Lmi1;->h:Lte0;

    iget-object v12, v0, Lmi1;->i:Lkotlin/jvm/functions/Function2;

    iget-object v13, v0, Lmi1;->j:Lte0;

    invoke-static/range {v2 .. v16}, LFB1;->I(Lh11;Ljj1;Ljava/util/ArrayList;ZZIFLjava/lang/String;FLte0;Lkotlin/jvm/functions/Function2;Lte0;LXB;II)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
