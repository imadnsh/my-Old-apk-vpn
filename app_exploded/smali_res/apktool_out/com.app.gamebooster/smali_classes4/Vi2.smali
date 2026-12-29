.class public final LVi2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final b:LVi2;


# instance fields
.field public final synthetic a:LXc1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LVi2;

    invoke-direct {v0}, LVi2;-><init>()V

    sput-object v0, LVi2;->b:LVi2;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LXc1;

    invoke-direct {v0}, LXc1;-><init>()V

    iput-object v0, p0, LVi2;->a:LXc1;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 1

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LVi2;->a:LXc1;

    invoke-virtual {v0, p1}, LXc1;->deserialize(LGM;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    iget-object v0, p0, LVi2;->a:LXc1;

    invoke-virtual {v0}, LXc1;->getDescriptor()LAQ1;

    move-result-object v0

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, LTi2;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LVi2;->a:LXc1;

    invoke-virtual {v0, p1, p2}, LXc1;->serialize(LI00;Ljava/lang/Object;)V

    return-void
.end method
