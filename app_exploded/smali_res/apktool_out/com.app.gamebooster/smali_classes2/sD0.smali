.class public final LsD0;
.super LIK1;
.source "SourceFile"


# instance fields
.field public final f:LgD0;

.field public final g:LgD0;


# direct methods
.method public constructor <init>(LgD0;LgD0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LsD0;->f:LgD0;

    iput-object p2, p0, LsD0;->g:LgD0;

    return-void
.end method


# virtual methods
.method public final Q()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LsD0;->f:LgD0;

    iget-object v0, v0, LgD0;->d:Ljava/lang/String;

    return-object v0
.end method
