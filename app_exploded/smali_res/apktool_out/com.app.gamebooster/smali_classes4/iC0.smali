.class public final LiC0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF0;


# static fields
.field public static final a:LiC0;

.field public static final b:LhC0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LiC0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LiC0;->a:LiC0;

    sget-object v0, LhC0;->b:LhC0;

    sput-object v0, LiC0;->b:LhC0;

    return-void
.end method


# virtual methods
.method public final deserialize(LGM;)Ljava/lang/Object;
    .locals 2

    const-string v0, "decoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->n(LGM;)LJB0;

    new-instance v0, LfC0;

    sget-object v1, Lv12;->a:Lv12;

    sget-object v1, LTB0;->a:LTB0;

    invoke-static {v1}, Lbz0;->c(LyF0;)LBj0;

    move-result-object v1

    invoke-virtual {v1, p1}, Lm0;->deserialize(LGM;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    invoke-direct {v0, p1}, LfC0;-><init>(Ljava/util/Map;)V

    return-object v0
.end method

.method public final getDescriptor()LAQ1;
    .locals 1

    sget-object v0, LiC0;->b:LhC0;

    return-object v0
.end method

.method public final serialize(LI00;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, LfC0;

    const-string v0, "encoder"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQF0;->o(LI00;)LVB0;

    sget-object v0, Lv12;->a:Lv12;

    sget-object v0, LTB0;->a:LTB0;

    invoke-static {v0}, Lbz0;->c(LyF0;)LBj0;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, LBj0;->serialize(LI00;Ljava/lang/Object;)V

    return-void
.end method
