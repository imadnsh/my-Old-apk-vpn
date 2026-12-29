.class public final LpD$a;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LpD;-><init>(LCo0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final i:LpD$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LpD$a;

    invoke-direct {v0}, LpD$a;-><init>()V

    sput-object v0, LpD$a;->i:LpD$a;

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

    new-instance v0, LoD;

    invoke-direct {v0}, LoD;-><init>()V

    return-object v0
.end method
