.class public final LGO;
.super LMZ;
.source "SourceFile"


# instance fields
.field public final synthetic a:LOl1;

.field public final synthetic b:LOw2;


# direct methods
.method public constructor <init>(LOl1;LOw2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGO;->a:LOl1;

    iput-object p2, p0, LGO;->b:LOw2;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    iget-object v0, p0, LGO;->b:LOw2;

    sget-object v1, LQF0;->b:Lds0;

    iput-object v1, v0, LOw2;->a:Ljava/lang/Object;

    return-void
.end method

.method public final b()V
    .locals 2

    iget-object v0, p0, LGO;->a:LOl1;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, LOl1;->setValue(Ljava/lang/Object;)V

    new-instance v0, Lds0;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lds0;-><init>(Z)V

    iget-object v1, p0, LGO;->b:LOw2;

    iput-object v0, v1, LOw2;->a:Ljava/lang/Object;

    return-void
.end method
