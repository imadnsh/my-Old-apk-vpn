.class public final LTA0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final a:LjU;

.field public final b:LEg2;

.field public final c:LOA0;

.field public final d:Lig2;

.field public final e:LpF1;


# direct methods
.method public constructor <init>(LjU;LEg2;LOA0;Lig2;LpF1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LTA0;->a:LjU;

    iput-object p2, p0, LTA0;->b:LEg2;

    iput-object p3, p0, LTA0;->c:LOA0;

    iput-object p4, p0, LTA0;->d:Lig2;

    iput-object p5, p0, LTA0;->e:LpF1;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    iget-object v0, p0, LTA0;->a:LjU;

    iget-object v0, v0, LjU;->d:Ljava/lang/Object;

    check-cast v0, LHU1;

    iget-object v1, p0, LTA0;->d:Lig2;

    invoke-interface {v1}, Lig2;->c()Lzx;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lzx;->h()LKU1;

    move-result-object v1

    :goto_0
    move-object v6, v1

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    goto :goto_0

    :goto_1
    const/4 v5, 0x0

    const/16 v7, 0x1f

    iget-object v2, p0, LTA0;->c:LOA0;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v2 .. v7}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object v8

    iget-object v1, p0, LTA0;->e:LpF1;

    invoke-virtual {v1}, LpF1;->d()Z

    move-result v10

    const/4 v12, 0x0

    const/16 v13, 0x3b

    const/4 v9, 0x0

    const/4 v11, 0x0

    invoke-static/range {v8 .. v13}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object v1

    iget-object v2, p0, LTA0;->b:LEg2;

    invoke-virtual {v0, v2, v1}, LHU1;->j(LEg2;LOA0;)LtI0;

    move-result-object v0

    return-object v0
.end method
