.class public final Ly22$a;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly22;-><init>(LCo0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:Ly22$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ly22$a;

    invoke-direct {v0}, Ly22$a;-><init>()V

    sput-object v0, Ly22$a;->i:Ly22$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    new-instance v0, Lx22;

    invoke-direct {v0}, Lx22;-><init>()V

    return-object v0
.end method
